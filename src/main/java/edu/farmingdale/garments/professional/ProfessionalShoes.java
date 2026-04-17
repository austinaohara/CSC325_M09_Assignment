package edu.farmingdale.garments.professional;

import edu.farmingdale.garments.Shoes;

public class ProfessionalShoes implements Shoes {
    @Override
    public String getStyle() {
        return "Professional";
    }

    @Override
    public String getName() {
        return "Oxford Shoes";
    }
}
