package edu.farmingdale.garments.casual;

import edu.farmingdale.garments.Shoes;

public class CasualShoes implements Shoes {
    @Override
    public String getStyle() {
        return "Casual";
    }

    @Override
    public String getName() {
        return "Sneakers";
    }
}
