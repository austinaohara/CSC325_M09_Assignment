package edu.farmingdale.driver;

import edu.farmingdale.factory.CasualGarmentFactory;
import edu.farmingdale.factory.GarmentFactory;
import edu.farmingdale.factory.PartyGarmentFactory;
import edu.farmingdale.factory.ProfessionalGarmentFactory;
import edu.farmingdale.garments.Pants;
import edu.farmingdale.garments.Shoes;
import edu.farmingdale.garments.Top;

/**
 * Driver class used to test the Abstract Factory implementation.
 */
public class GarmentSimulatorDriver {
    public static void main(String[] args) {
        displayOutfit(new ProfessionalGarmentFactory());
        displayOutfit(new CasualGarmentFactory());
        displayOutfit(new PartyGarmentFactory());
    }

    private static void displayOutfit(GarmentFactory factory) {
        Top top = factory.createTop();
        Pants pants = factory.createPants();
        Shoes shoes = factory.createShoes();

        System.out.println("Outfit style: " + top.getStyle());
        System.out.println("Top: " + top.getDescription());
        System.out.println("Pants: " + pants.getDescription());
        System.out.println("Shoes: " + shoes.getDescription());
        System.out.println("All garments match: " + stylesMatch(top, pants, shoes));
        System.out.println();
    }

    /**
     * Confirms that the selected products all belong to the same garment family.
     */
    private static boolean stylesMatch(Top top, Pants pants, Shoes shoes) {
        return top.getStyle().equals(pants.getStyle())
                && pants.getStyle().equals(shoes.getStyle());
    }
}
