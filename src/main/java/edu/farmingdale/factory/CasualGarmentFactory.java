package edu.farmingdale.factory;

import edu.farmingdale.garments.Pants;
import edu.farmingdale.garments.Shoes;
import edu.farmingdale.garments.Top;
import edu.farmingdale.garments.casual.CasualPants;
import edu.farmingdale.garments.casual.CasualShoes;
import edu.farmingdale.garments.casual.CasualTop;

public class CasualGarmentFactory implements GarmentFactory {
    @Override
    public Top createTop() {
        return new CasualTop();
    }

    @Override
    public Pants createPants() {
        return new CasualPants();
    }

    @Override
    public Shoes createShoes() {
        return new CasualShoes();
    }
}
