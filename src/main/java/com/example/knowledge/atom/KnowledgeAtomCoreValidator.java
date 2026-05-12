package com.example.knowledge.atom;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class KnowledgeAtomCoreValidator {
    private static final String SCHEMA_RESOURCE = "/schemas/knowledge-atom-core.schema.json";
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    public static final Set<String> REQUIRED_FIELDS = Set.of(
            "atom_id", "rule_type", "legal_level", "article_reference", "who", "how", "when", "what",
            "content_original", "is_ambiguous", "review_reason", "source_document", "specific_clause",
            "business_categories", "related_scenarios", "parameters", "where"
    );

    private static final Set<String> TEXT_FIELDS = Set.of(
            "atom_id", "rule_type", "legal_level", "article_reference", "content_original", "review_reason",
            "source_document", "specific_clause"
    );

    private static final Set<String> FIVE_W_ONE_H_FIELDS = Set.of("who", "how", "when", "what", "where");

    private final JsonSchema atomCoreJsonSchema;
    private final Validator beanValidator;

    public KnowledgeAtomCoreValidator() {
        this(loadAtomCoreJsonSchema(), buildBeanValidator());
    }

    KnowledgeAtomCoreValidator(JsonSchema atomCoreJsonSchema, Validator beanValidator) {
        this.atomCoreJsonSchema = atomCoreJsonSchema;
        this.beanValidator = beanValidator;
    }

    /**
     * Standalone input/output validator for repo-local fixture maps and importer payloads.
     *
     * <p>The validation chain is deliberately explicit for T-01-02-01:
     * JSON Schema Draft 2020-12 first, then service-level D-05 ambiguity rules.
     * Persistence paths should call {@link #requireValid(Map)} or
     * {@link #requireValidForPersistence(Map, KnowledgeAtomCore)} before save.</p>
     */
    public List<String> validate(Map<String, Object> atomJson) {
        List<String> errors = new ArrayList<>();
        if (atomJson == null) {
            return List.of("atom JSON is required");
        }

        errors.addAll(validateAgainstJsonSchema(atomJson));

        for (String field : REQUIRED_FIELDS) {
            if (!atomJson.containsKey(field)) {
                errors.add("missing required field: " + field);
            }
        }
        for (String field : atomJson.keySet()) {
            if (!REQUIRED_FIELDS.contains(field)) {
                errors.add("unknown additional field: " + field);
            }
        }
        if (!errors.isEmpty()) {
            return errors;
        }

        for (String field : TEXT_FIELDS) {
            Object value = atomJson.get(field);
            if (!(value instanceof String)) {
                errors.add(field + " must be a string");
            }
        }
        if (!(atomJson.get("is_ambiguous") instanceof Boolean)) {
            errors.add("is_ambiguous must be boolean");
        }
        if (!(atomJson.get("business_categories") instanceof List<?>)) {
            errors.add("business_categories must be an array");
        }
        if (!(atomJson.get("related_scenarios") instanceof List<?>)) {
            errors.add("related_scenarios must be an array");
        }
        if (!(atomJson.get("parameters") instanceof Map<?, ?>)) {
            errors.add("parameters must be a JSON object");
        }

        boolean ambiguous = Boolean.TRUE.equals(atomJson.get("is_ambiguous"));
        String reviewReason = stringValue(atomJson.get("review_reason"));
        for (String field : FIVE_W_ONE_H_FIELDS) {
            Object raw = atomJson.get(field);
            if (raw != null && !(raw instanceof String)) {
                errors.add(field + " must be a string or null");
                continue;
            }
            String value = stringValue(raw);
            if (value.isBlank() && (!ambiguous || reviewReason.isBlank())) {
                errors.add(field + " cannot be blank unless is_ambiguous=true and review_reason is non-blank");
            }
        }
        return errors;
    }

    public List<String> validateForPersistence(Map<String, Object> atomJson, KnowledgeAtomCore atomCore) {
        List<String> errors = new ArrayList<>(validate(atomJson));
        errors.addAll(validateBean(atomCore));
        return errors;
    }

    public void requireValid(Map<String, Object> atomJson) {
        List<String> errors = validate(atomJson);
        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(String.join("; ", errors));
        }
    }

    public void requireValidForPersistence(Map<String, Object> atomJson, KnowledgeAtomCore atomCore) {
        List<String> errors = validateForPersistence(atomJson, atomCore);
        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(String.join("; ", errors));
        }
    }

    private List<String> validateAgainstJsonSchema(Map<String, Object> atomJson) {
        JsonNode jsonNode = OBJECT_MAPPER.valueToTree(atomJson);
        Set<ValidationMessage> messages = atomCoreJsonSchema.validate(jsonNode);
        return messages.stream()
                .map(message -> "json schema violation: " + message.getMessage())
                .sorted()
                .toList();
    }

    private List<String> validateBean(KnowledgeAtomCore atomCore) {
        if (atomCore == null) {
            return List.of("atom core bean is required");
        }
        Set<ConstraintViolation<KnowledgeAtomCore>> violations = beanValidator.validate(atomCore);
        return violations.stream()
                .map(violation -> "bean validation violation: " + violation.getPropertyPath() + " " + violation.getMessage())
                .sorted()
                .collect(Collectors.toList());
    }

    private static JsonSchema loadAtomCoreJsonSchema() {
        JsonSchemaFactory factory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V202012);
        try (InputStream schemaStream = KnowledgeAtomCoreValidator.class.getResourceAsStream(SCHEMA_RESOURCE)) {
            if (schemaStream == null) {
                throw new IllegalStateException("missing JSON Schema resource: " + SCHEMA_RESOURCE);
            }
            return factory.getSchema(schemaStream);
        } catch (Exception exception) {
            throw new IllegalStateException("failed to load atom core JSON Schema", exception);
        }
    }

    private static Validator buildBeanValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        return factory.getValidator();
    }

    private static String stringValue(Object value) {
        return value == null ? "" : String.valueOf(value);
    }
}
