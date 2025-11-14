package com.gildedrose;

import java.util.ArrayList;

public class GildedRose {
	ArrayList<NormalItem> items;

    public GildedRose(ArrayList<NormalItem> items) {
        this.items = items;
    }

    /* ***** */
    
    public ArrayList<NormalItem> getItems() {
		return items;
	}
    
    /* ***** */
    
    public void updateQuality() {
		for (NormalItem item : items) {
			item.passDay();
		}
	}
    
}
