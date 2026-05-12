package com.example.knowledge.common;

/**
 * Static authority tier from the source deck. Source type/provenance stays separate from legal level.
 */
public enum LegalLevel {
    LEVEL_1_REGULATORY(1, "regulatory/external mandatory source", "监管/外部强制性来源"),
    LEVEL_2_INTERNAL_POLICY(2, "internal business-domain policy/procedure", "内部业务制度/流程"),
    LEVEL_3_OPERATING_MANUAL(3, "operating execution manual/detail", "操作执行手册/细则");

    private final int tier;
    private final String labelEn;
    private final String labelZh;

    LegalLevel(int tier, String labelEn, String labelZh) {
        this.tier = tier;
        this.labelEn = labelEn;
        this.labelZh = labelZh;
    }

    public int tier() { return tier; }
    public String labelEn() { return labelEn; }
    public String labelZh() { return labelZh; }
}
