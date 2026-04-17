package edu.farmingdale.garments.party;

import edu.farmingdale.garments.Pants;

public class PartyPants implements Pants {
    @Override
    public String getStyle() {
        return "Party";
    }

    @Override
    public String getName() {
        return "Slim Trousers";
    }
}
