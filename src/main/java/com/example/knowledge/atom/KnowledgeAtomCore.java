package com.example.knowledge.atom;

import com.example.knowledge.common.LegalLevel;
import com.example.knowledge.common.RuleTypeCode;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * Immutable canonical 17-field atom core. Lifecycle/version/audit fields intentionally live outside this record.
 */
public record KnowledgeAtomCore(
        @JsonProperty("atom_id") String atomId,
        @JsonProperty("rule_type") RuleTypeCode ruleType,
        @JsonProperty("legal_level") LegalLevel legalLevel,
        @JsonProperty("article_reference") String articleReference,
        @JsonProperty("who") UnknownableText who,
        @JsonProperty("how") UnknownableText how,
        @JsonProperty("when") UnknownableText when,
        @JsonProperty("what") UnknownableText what,
        @JsonProperty("content_original") String contentOriginal,
        @JsonProperty("is_ambiguous") boolean isAmbiguous,
        @JsonProperty("review_reason") String reviewReason,
        @JsonProperty("source_document") String sourceDocument,
        @JsonProperty("specific_clause") String specificClause,
        @JsonProperty("business_categories") List<String> businessCategories,
        @JsonProperty("related_scenarios") List<String> relatedScenarios,
        @JsonProperty("parameters") Map<String, Object> parameters,
        @JsonProperty("where") UnknownableText where
) {
}
