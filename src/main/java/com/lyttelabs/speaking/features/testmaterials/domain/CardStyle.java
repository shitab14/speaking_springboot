package com.lyttelabs.speaking.features.testmaterials.domain;

/**
 * How the app draws a material's card. Colors are "#RRGGBB" strings chosen on the server so
 * the look can change without an app release.
 *
 * @param backgroundImageUrl optional; when present the app shows it instead of the background color
 * @param marginColor        color of the frame around the card
 */
public record CardStyle(
        String backgroundColor,
        String backgroundImageUrl,
        String marginColor,
        String titleColor) {
}
