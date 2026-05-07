package com.utad.inso.diso.proyectoFinal.characters.player;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public class PlayerBase extends Player {

	//protected Level level; TODO: parafernalia de los niveles (state)
	protected Action action;
	protected Inventory inventory;
	
	public PlayerBase(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon);
		// TODO Auto-generated constructor stub
	}
	
	public Player tickDecorator() {
		return this; //se devuelve él mismo (base)
	}
	
	public void playerTurn() {
		manageMenu();
	}
	
	public void manageMenu() {
		
		Scanner sc = new Scanner(System.in);
		int selection = 0;
		
		do {
			System.out.println("✧･ﾟ: *✧･ﾟ:* 𓆩 T U   T U R N O 𓆪 *:･ﾟ✧*:･ﾟ✧");
			System.out.println("1 - Atacar \n2 - Defender \n3 - Analizar \n4 - Usar");
			System.out.println("Elige tu acción: ");
			selection = sc.nextInt();
		}while(selection < 1 || selection > 4);
		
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
		
	}
	
	
	public void attackAction() {
		
		System.out.println("Elegiste atacar.");
		this.action = new AttackBase();
		
		action.execute(null, null); //TODO
				
	}
	
	public void defenceAction() {
		
		System.out.println("Elegiste defenderte.");
		this.action = new GuardAction();
		
		action.execute(null, null); //TODO
		
	}
	
	public void analyzeAction() {
		
		System.out.println("Elegiste analizar al enemigo.");
		//TODO
		
	}
	
	public void itemAction() {
		
		System.out.println("Elegiste usar algo de tu inventario.");
		inventory.menuInventory();
		inventory.logicaInventory();
		
	}
	
	
	
}
