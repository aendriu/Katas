package tests;

import java.util.ArrayList;
import java.util.List;

import com.gildedrose.AgedBrie;
import com.gildedrose.ConjuredItem;
import com.gildedrose.GildedRose;
import com.gildedrose.Item;
import com.gildedrose.NormalItem;
import com.gildedrose.Sulfuras;
import com.gildedrose.Ticket;

public class Avvio {
	
		public static void main(String[] args) {
			
			NormalItem i1 = new NormalItem("Mela", 10, 20);
			NormalItem i2 = new AgedBrie(2, 0);
			NormalItem i3 = new Sulfuras(0, 80);
			NormalItem i4 = new Ticket(15, 20);
			NormalItem i5 = new ConjuredItem("Il mio codice di LASD", 10, 49);

			ArrayList<NormalItem> items = new ArrayList<NormalItem>();
			items.add(i1);
			items.add(i2);
			items.add(i3);
			items.add(i4);
			items.add(i5);
			
			GildedRose gr = new GildedRose(items);
					
			/* ***** */ 
			
			Test.passNdaysLive(100, gr);
			
	}
}
