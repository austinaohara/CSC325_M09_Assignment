package edu.farmingdale.factory;

import edu.farmingdale.garments.Pants;
import edu.farmingdale.garments.Shoes;
import edu.farmingdale.garments.Top;
import edu.farmingdale.garments.party.PartyPants;
import edu.farmingdale.garments.party.PartyShoes;
import edu.farmingdale.garments.party.PartyTop;

public class PartyGarmentFactory implements GarmentFactory {
    @Override
    public Top createTop() {
        return new PartyTop();
    }

    @Override
    public Pants createPants() {
        return new PartyPants();
    }

    @Override
    public Shoes createShoes() {
        return new PartyShoes();
    }
}
