package com.utad.inso.diso.proyectoFinal.characters.inventory;

import java.util.ArrayList;

public class Inventory {
	
	protected ArrayList<Potion> potions = new ArrayList<>();
	//protected ArrayList<Sword> swords = new ArrayList<>();
	//protected ArrayList<Shield> shields = new ArrayList<>();
	//TODO: esto ya es el resto de inventario, de momento sólo potis
	
	public void showInventory() {
		
		showPotions();
		//showSwords();
		//showShields();
		
	}
	
	public void showPotions() {
		
		for(Potion p : potions) {
			System.out.println(p); //se van imprimiendo los toStrings de cada poti
		}
		
	}
	
}
