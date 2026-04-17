package edu.farmingdale.garments.casual;

import edu.farmingdale.garments.Top;

public class CasualTop implements Top {
    @Override
    public String getStyle() {
        return "Casual";
    }

    @Override
    public String getName() {
        return "T-Shirt";
    }
}
