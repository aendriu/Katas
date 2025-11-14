package tests;
import com.gildedrose.Item;
import com.gildedrose.NormalItem;

import java.io.IOException;
import java.util.ArrayList;

import com.gildedrose.GildedRose;

public class Test {

	/* ***** */
	
	public static void printItems(ArrayList<NormalItem> arrayList) {
	    System.out.println("   Name | SellIn | Quality");
		for (Item item : arrayList) {
	        System.out.println(" * " + item);
	    }
	    System.out.println("------------------------");
	}
	
	/* ***** */
	
	public static void passNdays(int n, GildedRose gr) {
		for (int day = 0; day < n; day++) {
			gr.updateQuality();
		}
	}
	
	/* ***** */
	
	public static void passNdaysLive(int n, GildedRose gr) {
		for (int day = 0; day < n; day++) {
			System.out.println("---- Giorno " + (day + 1) + " ----");
			gr.updateQuality();
			printItems(gr.getItems());
			try {
				System.in.read();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	
	/* ***** */
}
