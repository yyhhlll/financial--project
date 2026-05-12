package com.example.knowledge.atom;

import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class KnowledgeAtomCoreValidationTest {
    private final KnowledgeAtomCoreValidator validator = new KnowledgeAtomCoreValidator();

    @Test
    void validFixtureAtomShapePassesStandaloneValidation() {
        Map<String, Object> atom = validAtom();
        assertTrue(validator.validate(atom).isEmpty());
    }

    @Test
    void missingEveryRequiredFieldIsRejectedIndependently() {
        for (String field : KnowledgeAtomCoreValidator.REQUIRED_FIELDS) {
            Map<String, Object> atom = validAtom();
            atom.remove(field);
            assertFalse(validator.validate(atom).isEmpty(), "Expected missing field to fail: " + field);
        }
    }

    @Test
    void unknownAdditionalPropertiesAndWrongParameterTypeFailClosed() {
        Map<String, Object> atom = validAtom();
        atom.put("version_number", 2);
        assertTrue(validator.validate(atom).stream().anyMatch(error -> error.contains("unknown additional field")));

        Map<String, Object> invalidParameters = validAtom();
        invalidParameters.put("parameters", List.of("not", "object"));
        assertTrue(validator.validate(invalidParameters).stream().anyMatch(error -> error.contains("parameters")));
    }

    @Test
    void persistenceValidationCombinesJsonSchemaBeanValidationAndAmbiguityRules() {
        Map<String, Object> atomJson = validAtom();
        KnowledgeAtomCore atomCore = validAtomCore();

        assertTrue(validator.validateForPersistence(atomJson, atomCore).isEmpty());

        KnowledgeAtomCore invalidBean = new KnowledgeAtomCore(
                " ",
                atomCore.ruleType(),
                atomCore.legalLevel(),
                atomCore.articleReference(),
                atomCore.who(),
                atomCore.how(),
                atomCore.when(),
                atomCore.what(),
                atomCore.contentOriginal(),
                atomCore.isAmbiguous(),
                atomCore.reviewReason(),
                atomCore.sourceDocument(),
                atomCore.specificClause(),
                atomCore.businessCategories(),
                atomCore.relatedScenarios(),
                atomCore.parameters(),
                atomCore.where()
        );

        assertTrue(validator.validateForPersistence(atomJson, invalidBean).stream()
                .anyMatch(error -> error.contains("bean validation violation")));
    }

    @Test
    void silentBlankFourWOneHFieldsFailUnlessExplicitlyAmbiguousWithReason() {
        for (String field : List.of("who", "how", "when", "what", "where")) {
            Map<String, Object> atom = validAtom();
            atom.put(field, " ");
            atom.put("is_ambiguous", false);
            atom.put("review_reason", "");
            assertFalse(validator.validate(atom).isEmpty(), "Expected silent blank to fail: " + field);

            atom.put("is_ambiguous", true);
            atom.put("review_reason", "原文缺失该要素，需人工复核");
            assertTrue(validator.validate(atom).isEmpty(), "Expected explicit ambiguity to pass: " + field);
        }
    }

    private static Map<String, Object> validAtom() {
        Map<String, Object> atom = new LinkedHashMap<>();
        atom.put("atom_id", "YZ-PSM-OBL-00001");
        atom.put("rule_type", "OBLIGATION");
        atom.put("legal_level", "LEVEL_3_OPERATING_MANUAL");
        atom.put("article_reference", "一、（一）第一段");
        atom.put("who", "银行业金融机构（银行）");
        atom.put("how", "仅允许开立一个");
        atom.put("when", "自2016年12月1日起");
        atom.put("what", "同一个人开立的I类银行结算账户");
        atom.put("content_original", "自2016年12月1日起，银行业金融机构为个人开立银行结算账户的，同一个人在同一家银行只能开立一个I类户。");
        atom.put("is_ambiguous", false);
        atom.put("review_reason", "");
        atom.put("source_document", "中国人民银行关于加强支付结算管理防范电信网络新型违法犯罪有关事项的通知（银发〔2016〕261号）");
        atom.put("specific_clause", "");
        atom.put("business_categories", List.of("支付结算", "账户管理", "反电信诈骗"));
        atom.put("related_scenarios", List.of("个人账户开立", "账户分类管理"));
        atom.put("parameters", Map.of("account_type", "I类户"));
        atom.put("where", "同一法人银行内");
        return atom;
    }

    private static KnowledgeAtomCore validAtomCore() {
        return new KnowledgeAtomCore(
                "YZ-PSM-OBL-00001",
                com.example.knowledge.common.RuleTypeCode.OBLIGATION,
                com.example.knowledge.common.LegalLevel.LEVEL_3_OPERATING_MANUAL,
                "一、（一）第一段",
                UnknownableText.known("银行业金融机构（银行）"),
                UnknownableText.known("仅允许开立一个"),
                UnknownableText.known("自2016年12月1日起"),
                UnknownableText.known("同一个人开立的I类银行结算账户"),
                "自2016年12月1日起，银行业金融机构为个人开立银行结算账户的，同一个人在同一家银行只能开立一个I类户。",
                false,
                "",
                "中国人民银行关于加强支付结算管理防范电信网络新型违法犯罪有关事项的通知（银发〔2016〕261号）",
                "",
                List.of("支付结算", "账户管理", "反电信诈骗"),
                List.of("个人账户开立", "账户分类管理"),
                Map.of("account_type", "I类户"),
                UnknownableText.known("同一法人银行内")
        );
    }
}
