package com.gildedrose;

public class AgedBrie extends NormalItem{
		
	/* **** */
	
	public AgedBrie(int sellIn, int quality) {
		super("Aged Brie", sellIn, quality);
	}
	
	/* ***** */
	
	public void passDay() {
		sellIn -= 1;
		if(sellIn < 0) {
			quality += 2;
		} else {
			quality += 1;
		}
		if(quality > 50) {
			quality = 50;
		}
	}
	


}
