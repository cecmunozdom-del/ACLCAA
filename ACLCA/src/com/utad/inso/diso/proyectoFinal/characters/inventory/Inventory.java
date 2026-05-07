package com.utad.inso.diso.proyectoFinal.characters.inventory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.inventory.edibles.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Inventory {
	
	Scanner sc = new Scanner (System.in);
	
	protected ArrayList<Edible> potions = new ArrayList<>();
	protected ArrayList<PlayerWeapons> weapons = new ArrayList<>(); //esto igual sería más con la clase Weapon que me acabo de dar cuenta de que existe 
	//protected ArrayList<Shield> shields = new ArrayList<>();
	
	/*
	public void showInventory() {
		
		System.out.println("-- Mostrando inventario --\n");
		
		showPotions();
		showWeapons();
		//showShields();
		
	}
	*/
	
	public void showPotions() {
		
		System.out.println("- Consumibles -\n");
		for(Edible p : potions) {
			System.out.println(p); //se van imprimiendo los toStrings de cada poti
		}
		
	}
	
	public void showWeapons() {
		
		System.out.println("- Armas -\n");
		for(PlayerWeapons w : weapons) {
			System.out.println(w); //se van imprimiendo los toStrings de cada arma
		}
		
	}
	
	public void showArmors() {
		
		System.out.println("- Armaduras -\n");
		
		
	}
	
	
	//esto siguiente podría moverse a Inventory:
		public int menuInventory() {
			
			int option = 0;
			
			do {
				System.out.println("¿Qué quieres usar?");
				System.out.println("1 - Comestibles");
				System.out.println("2 - Armas");
				System.out.println("3 - Armaduras");
				option = sc.nextInt();
			}while(option < 1 || option > 3);
		
			switch(option) {
				case 1 : this.showPotions(); break;
				case 2 : this.showWeapons(); break;
				case 3 : this.showArmors(); break;
				default : System.out.println("Opción no válida"); 
			}
			
			return option;
			
		}
		
		public void logicaInventory() {
			
			//aquí ya le has mostrado todo lo que tienes, le tienes que dejar elegir:
			System.out.println("¿Cuál eliges?");
			//hmmmmmmmmmmmm
			
		}
	
}
