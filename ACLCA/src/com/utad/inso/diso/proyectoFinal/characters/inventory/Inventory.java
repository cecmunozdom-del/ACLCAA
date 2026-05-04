package com.utad.inso.diso.proyectoFinal.characters.inventory;

import java.util.ArrayList;

import com.utad.inso.diso.proyectoFinal.characters.inventory.potions.Potion;

public class Inventory {
	
	protected ArrayList<Potion> potions = new ArrayList<>();
	//protected ArrayList<Sword> swords = new ArrayList<>(); //esto igual sería más con la clase Weapon que me acabo de dar cuenta de que existe 
	//protected ArrayList<Shield> shields = new ArrayList<>();
	
	public void showInventory() {
		
		showPotions();
		//showSwords();
		//showShields();
		
	}
	
	public void showPotions() {
		
		System.out.println("Showing potions: \n");
		for(Potion p : potions) {
			System.out.println(p); //se van imprimiendo los toStrings de cada poti
		}
		
	}
	
}
