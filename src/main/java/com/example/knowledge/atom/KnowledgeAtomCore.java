package com.example.knowledge.atom;

import com.example.knowledge.common.LegalLevel;
import com.example.knowledge.common.RuleTypeCode;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.Map;

/**
 * Immutable canonical 17-field atom core. Lifecycle/version/audit fields intentionally live outside this record.
 */
public record KnowledgeAtomCore(
        @JsonProperty("atom_id") @NotBlank String atomId,
        @JsonProperty("rule_type") @NotNull RuleTypeCode ruleType,
        @JsonProperty("legal_level") @NotNull LegalLevel legalLevel,
        @JsonProperty("article_reference") @NotBlank String articleReference,
        @JsonProperty("who") @NotNull UnknownableText who,
        @JsonProperty("how") @NotNull UnknownableText how,
        @JsonProperty("when") @NotNull UnknownableText when,
        @JsonProperty("what") @NotNull UnknownableText what,
        @JsonProperty("content_original") @NotBlank String contentOriginal,
        @JsonProperty("is_ambiguous") boolean isAmbiguous,
        @JsonProperty("review_reason") @NotNull String reviewReason,
        @JsonProperty("source_document") @NotBlank String sourceDocument,
        @JsonProperty("specific_clause") String specificClause,
        @JsonProperty("business_categories") @NotNull List<String> businessCategories,
        @JsonProperty("related_scenarios") @NotNull List<String> relatedScenarios,
        @JsonProperty("parameters") @NotNull Map<String, Object> parameters,
        @JsonProperty("where") @NotNull UnknownableText where
) {
}
