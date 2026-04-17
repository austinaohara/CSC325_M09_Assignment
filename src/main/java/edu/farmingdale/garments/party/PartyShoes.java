package edu.farmingdale.garments.party;

import edu.farmingdale.garments.Shoes;

public class PartyShoes implements Shoes {
    @Override
    public String getStyle() {
        return "Party";
    }

    @Override
    public String getName() {
        return "Loafers";
    }
}
