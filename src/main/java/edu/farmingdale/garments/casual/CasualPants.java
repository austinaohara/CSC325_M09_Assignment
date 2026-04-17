package edu.farmingdale.garments.casual;

import edu.farmingdale.garments.Pants;

public class CasualPants implements Pants {
    @Override
    public String getStyle() {
        return "Casual";
    }

    @Override
    public String getName() {
        return "Jeans";
    }
}
