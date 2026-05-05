package com.utad.inso.diso.proyectoFinal.characters.inventory;

import java.util.ArrayList;

import com.utad.inso.diso.proyectoFinal.characters.inventory.potions.Edible;

public class Inventory {
	
	protected ArrayList<Edible> potions = new ArrayList<>();
	//protected ArrayList<Sword> swords = new ArrayList<>(); //esto igual sería más con la clase Weapon que me acabo de dar cuenta de que existe 
	//protected ArrayList<Shield> shields = new ArrayList<>();
	
	public void showInventory() {
		
		System.out.println("-- Mostrando inventario --\n");
		
		showPotions();
		//showSwords();
		//showShields();
		
	}
	
	public void showPotions() {
		
		System.out.println("- Consumibles -\n");
		for(Edible p : potions) {
			System.out.println(p); //se van imprimiendo los toStrings de cada poti
		}
		
	}
	
}
