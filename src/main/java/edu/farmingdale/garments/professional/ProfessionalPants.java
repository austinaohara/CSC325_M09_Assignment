package edu.farmingdale.garments.professional;

import edu.farmingdale.garments.Pants;

public class ProfessionalPants implements Pants {
    @Override
    public String getStyle() {
        return "Professional";
    }

    @Override
    public String getName() {
        return "Dress Pants";
    }
}
