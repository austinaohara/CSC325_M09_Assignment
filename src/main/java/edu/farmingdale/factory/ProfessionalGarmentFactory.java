package edu.farmingdale.factory;

import edu.farmingdale.garments.Pants;
import edu.farmingdale.garments.Shoes;
import edu.farmingdale.garments.Top;
import edu.farmingdale.garments.professional.ProfessionalPants;
import edu.farmingdale.garments.professional.ProfessionalShoes;
import edu.farmingdale.garments.professional.ProfessionalTop;

public class ProfessionalGarmentFactory implements GarmentFactory {
    @Override
    public Top createTop() {
        return new ProfessionalTop();
    }

    @Override
    public Pants createPants() {
        return new ProfessionalPants();
    }

    @Override
    public Shoes createShoes() {
        return new ProfessionalShoes();
    }
}
