package com.lyttelabs.speaking.shared.domain;

import java.util.Locale;

/** Languages the API can answer in. English is the default and the fallback for everything. */
public enum Language {
    EN("en"),
    NB("nb");

    public static final Language DEFAULT = EN;

    private final String code;

    Language(String code) {
        this.code = code;
    }

    /** The code stored in {@code language_code} columns, e.g. {@code "nb"}. */
    public String code() {
        return code;
    }

    /**
     * Picks the language from an {@code Accept-Language} header value such as {@code "nb-NO,nb;q=0.9,en;q=0.8"}.
     * Only the primary tag counts ({@code no}, {@code nn} and {@code nb-NO} are Norwegian). The first supported
     * entry wins; a missing, blank or unsupported header gives {@link #DEFAULT}.
     */
    public static Language fromAcceptLanguage(String headerValue) {
        if (headerValue == null || headerValue.isBlank()) {
            return DEFAULT;
        }
        for (String entry : headerValue.split(",")) {
            String tag = entry.split(";", 2)[0].trim().toLowerCase(Locale.ROOT);
            String primary = tag.split("-", 2)[0];
            switch (primary) {
                case "en" -> {
                    return EN;
                }
                case "nb", "no", "nn" -> {
                    return NB;
                }
                default -> {
                    // not supported: try the next entry
                }
            }
        }
        return DEFAULT;
    }
}
