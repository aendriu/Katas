package com.gildedrose;

public class Ticket extends NormalItem{
	
	public Ticket(int sellIn, int quality) {
		super("Backstage passes to a TAFKAL80ETC concert" ,sellIn, quality);
	}
	
	/* ***** */

	public void passDay() {
		sellIn -= 1;
		if(sellIn < 0) {
			quality = 0;
		} else if(sellIn < 5) {
			quality += 3;
		} else if(sellIn < 10) {
			quality += 2;
		} else {
			quality += 1;
		}
		
	}
	
}
