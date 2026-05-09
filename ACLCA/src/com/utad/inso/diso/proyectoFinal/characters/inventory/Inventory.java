package com.utad.inso.diso.proyectoFinal.characters.inventory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.inventory.edibles.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Inventory {
	
	Scanner sc = new Scanner (System.in);
	
	protected ArrayList<Edibles> edibles;
	protected ArrayList<PlayerWeapons> weapons;
	//protected ArrayList<Armors> armors
	
	public Inventory() {
		edibles = new ArrayList<>();
	    weapons = new ArrayList<>();
		//armors = new ArrayList<>();
	}
	
	public int menuInventory() {
		
		int option = 0;
		
		do {
			System.out.println("¿Qué quieres usar?");
			System.out.println("1 - Comestibles");
			System.out.println("2 - Armas");
			//System.out.println("3 - Armaduras");
			option = sc.nextInt();
		}while(option < 1 || option > 2);
	
		switch(option) {
			case 1 : showPotions();  break;
			case 2 : showWeapons(); break;
			//case 3 : this.showArmors(); break;
			default : System.out.println("Opción no válida"); 
		}
		
		return option;
		
	}
	
	public void showPotions() {
		
		System.out.println("- Consumibles -\n");
		for(int i = 0; i < edibles.size(); i++) {
			System.out.println((i+1) + " - " + edibles.get(i));
		}
		
	}
	
	public void showWeapons() {
		
		System.out.println("- Armas -\n");
		for(int i = 0; i < weapons.size(); i++) {
			System.out.println((i+1) + " - " + weapons.get(i));
		}
		
	}
	
	/*
	public void showArmors() {
		
		System.out.println("- Armaduras -\n");
		
		
	}
	*/
	
	public Edibles chooseEdible() {
		
		int selected = 0;
		
		do {
			System.out.println("¿Cuál eliges? ->");
			selected = sc.nextInt();
		}while(selected < 0 || selected > edibles.size());
		
		Edibles edibleSelected = edibles.get(selected - 1);
		System.out.println("Consumible aplicado");
		return edibleSelected;
		
	}
	
	public PlayerWeapons choosePlayerWeapon() {
		
		int selected = 0;
		
		do {
			System.out.println("¿Cuál eliges? ->");
			selected = sc.nextInt();
		}while(selected < 0 || selected > edibles.size());
		
		PlayerWeapons weaponSelected = weapons.get(selected - 1);
		weapons.remove(selected - 1); //se quita del arraylist el arma antigua
		System.out.println("Arma equipada");
		return weaponSelected;
	
	}
	
	//Métodos add y remove de los ArrayList
	public void addEdible(Edibles newEdible) {
		edibles.add(newEdible);
	}
	
	public void removeEdible(int index) {
		edibles.remove(index); //revisar
	}
	
	public void addWeapon(Weapon actualWeapon) {
		weapons.add((PlayerWeapons) actualWeapon); //revisar casteo este
	}
	
	public PlayerWeapons getWeapon(int index) {
		return weapons.get(index);
	}
	
	public void removeWeapon(int index) {
		weapons.remove(index); //revisar
	}

	
	
}
