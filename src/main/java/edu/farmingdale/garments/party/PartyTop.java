package edu.farmingdale.garments.party;

import edu.farmingdale.garments.Top;

public class PartyTop implements Top {
    @Override
    public String getStyle() {
        return "Party";
    }

    @Override
    public String getName() {
        return "Sequin Top";
    }
}
