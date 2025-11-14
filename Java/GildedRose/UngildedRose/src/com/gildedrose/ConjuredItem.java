package com.gildedrose;

public class ConjuredItem extends NormalItem{
	
	public ConjuredItem(String name ,int sellIn, int quality) {
		super(name, sellIn, quality);
	}
	
	/* ***** */
	
	public void passDay() {
		sellIn -= 1;
		if(sellIn < 0) {
			quality -= 4;
		} else {
			quality -= 2;
		}
		if(quality < 0) {
			quality = 0;
		}
	}

}
