package com.utad.inso.diso.proyectoFinal.characters.inventory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.edibles.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Inventory {
	
	Scanner sc;
	
	protected ArrayList<Edible> edibles;
	protected ArrayList<PlayerWeapons> weapons;
	
	public Inventory() {
		edibles = new ArrayList<Edible>();
	    weapons = new ArrayList<PlayerWeapons>();
	    
	    sc = GameController.getInstance().getScanner();
	}
	
	public int menuInventory() {
		
		int option = 0;
		
		do {
			System.out.println("¿Qué quieres usar?");
			System.out.println("1 - Comestibles. Quedan: "+edibles.size());
			System.out.println("2 - Armas. Tienes: "+weapons.size());
			option = sc.nextInt();
		}while(option < 1 || option > 2);
		
		return option;
		
	}
	
	public void showEdibles() {
		
		System.out.println("- Consumibles -\n");
		for(int i = 0; i < edibles.size(); i++) {
			System.out.println((i+1) + " - " + edibles.get(i));
		}
		
	}
	
	public void showWeapons() {
		
		System.out.println("- Armas -\n");
		for(int i = 0; i < weapons.size(); i++) {
			System.out.println((i+1) + " - " + weapons.get(i).WeaponGetName());
		}
		
	}
	
	public Edible chooseEdible() {
		
		int selected = 0;
		if(edibles.size() <= 0) {
			System.out.println("No tienes nada que elegir");
			return null;
		}
		do {
			System.out.println("¿Cuál eliges? ->");
			selected = sc.nextInt();
		}while(selected <= 0 || selected > edibles.size());
		
		Edible edibleSelected = edibles.get(selected - 1);
		edibles.remove(selected -1);
		System.out.println("Consumible aplicado");
		return edibleSelected;
		
	}
	
	public PlayerWeapons choosePlayerWeapon() {
		
		int selected = 0;
		
		do {
			System.out.println("¿Cuál eliges? ->");
			selected = sc.nextInt();
		}while(selected < 0 || selected > weapons.size());
		
		PlayerWeapons weaponSelected = weapons.get(selected - 1);
		weapons.remove(selected - 1); //se quita del arraylist el arma antigua
		System.out.println("Arma equipada");
		return weaponSelected;
	
	}
	
	//Métodos add y remove de los ArrayList
	public void addEdible(Edible newEdible) {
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
	
	public ArrayList<PlayerWeapons> getWeapons(){
		return this.weapons;
	}

	
	
}
