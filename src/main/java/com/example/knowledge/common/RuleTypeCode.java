package com.example.knowledge.common;

/**
 * The seven canonical rule types named by the PPT. The catalog module may add versioned aliases
 * and subtypes later, but must not invent extra canonical core types without source evidence.
 */
public enum RuleTypeCode {
    PROHIBITION("禁止类"),
    OBLIGATION("义务类"),
    AUTHORIZATION("授权类"),
    LIMITATION("限制类"),
    PROCEDURE("程序类"),
    DISCLOSURE("披露类"),
    PENALTY("处罚类");

    private final String displayNameZh;

    RuleTypeCode(String displayNameZh) {
        this.displayNameZh = displayNameZh;
    }

    public String displayNameZh() { return displayNameZh; }
}
