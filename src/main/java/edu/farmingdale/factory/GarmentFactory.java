package edu.farmingdale.factory;

import edu.farmingdale.garments.Pants;
import edu.farmingdale.garments.Shoes;
import edu.farmingdale.garments.Top;

/**
 * Abstract factory for creating a matching family of garments.
 */
public interface GarmentFactory {
    Top createTop();

    Pants createPants();

    Shoes createShoes();
}
