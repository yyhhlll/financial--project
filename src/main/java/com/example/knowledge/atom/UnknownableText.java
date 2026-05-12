package com.example.knowledge.atom;

public record UnknownableText(String value, boolean unknown) {
    public static UnknownableText known(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("known text must be non-blank");
        }
        return new UnknownableText(value, false);
    }

    public static UnknownableText unknown() {
        return new UnknownableText(null, true);
    }

    public boolean isBlankOrUnknown() {
        return unknown || value == null || value.isBlank();
    }
}
