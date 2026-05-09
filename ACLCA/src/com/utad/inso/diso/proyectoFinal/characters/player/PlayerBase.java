package com.utad.inso.diso.proyectoFinal.characters.player;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.edibles.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class PlayerBase extends Player {

	//protected Level level; TODO: parafernalia de los niveles (state)
	protected PlayerAction action;
	protected Inventory inventory;
	
	Scanner sc = new Scanner(System.in);
	
	public PlayerBase(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon);
		this.inventory = new Inventory();
		// TODO Auto-generated constructor stub
	}
	
	public Player tickDecorator() {
		return this; //se devuelve él mismo (base)
	}
	
	public PlayerAction playerLogic() {
		int selection = menuSelection();
		return menuLogic(selection);
	}
	
	public int menuSelection() {
		
		int selection = 0;
		
		do {
			System.out.println("✧･ﾟ: *✧･ﾟ:* 𓆩 T U   T U R N O 𓆪 *:･ﾟ✧*:･ﾟ✧");
			System.out.println("1 - Atacar \n2 - Defender \n3 - Analizar \n4 - Usar");
			System.out.println("Elige tu acción: ");
			selection = sc.nextInt();
		}while(selection < 1 || selection > 4);
		
		return selection;
		
	}
	
	public PlayerAction menuLogic(int selection) {
		
		switch(selection) {
			
			case 1 :  
				attackAction();
				break;
			
			case 2 :  
				defenceAction(); 
				break;
				
			case 3 :  
				analyzeAction(); 
				break;
				
			case 4 :  
				itemAction(); 
				break;
				
			default: System.out.println("Opción no válida.");
		}
		
		return action;
		
	}
	
	
	public PlayerAction attackAction() {
		
		System.out.println("Elegiste atacar.");
		this.action = new AttackBase();
		return action;
				
	}
	
	public PlayerAction defenceAction() {
		
		System.out.println("Elegiste defenderte.");
		this.action = new GuardAction();
		return action;
		
	}
	
	public PlayerAction analyzeAction() {
		
		System.out.println("Elegiste analizar al enemigo.");
		this.action = new AnalyzeAction();
		return action;
		
	}
	
	public PlayerAction itemAction() {
		
		System.out.println("Elegiste usar algo de tu inventario.");
		inventory.menuInventory();
		
		this.action = new ItemAction();
		return action;
		
	}
	
	public void useEdible() {
		Edibles edibleSelected = inventory.chooseEdible();
		
		if(edibleSelected instanceof AgilityEdible) {
			//esto lo tengo que pensar hold it
		}
	}
	
	public void changeWeapon() {
		
		Weapon actualWeapon = this.getWeapon();
		PlayerWeapons newWeapon = inventory.choosePlayerWeapon();
		
		this.setWeapon(newWeapon); 
		if(actualWeapon != null) inventory.addWeapon(actualWeapon); //se añade al arraylist el arma nueva
		
	}
	
	public Inventory getInventory() {
		return this.inventory;
	}
	
	
}
