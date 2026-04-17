package edu.farmingdale.garments;

/**
 * Common behavior shared by all garment products.
 */
public interface Garment {
    String getStyle();

    String getName();

    default String getDescription() {
        return getStyle() + " " + getName();
    }
}
