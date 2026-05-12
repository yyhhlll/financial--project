package com.example.knowledge.atom;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class KnowledgeAtomCoreValidator {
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

    public List<String> validate(Map<String, Object> atomJson) {
        List<String> errors = new ArrayList<>();
        if (atomJson == null) {
            return List.of("atom JSON is required");
        }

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

    public void requireValid(Map<String, Object> atomJson) {
        List<String> errors = validate(atomJson);
        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(String.join("; ", errors));
        }
    }

    private static String stringValue(Object value) {
        return value == null ? "" : String.valueOf(value);
    }
}
