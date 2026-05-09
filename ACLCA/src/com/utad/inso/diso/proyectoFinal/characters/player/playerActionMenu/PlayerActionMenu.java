package com.utad.inso.diso.proyectoFinal.characters.player.playerActionMenu;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;

public class PlayerActionMenu {


	private PlayerAction action;
	private Scanner sc;
	public PlayerActionMenu() {
		sc = new Scanner(System.in);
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

	public PlayerAction menuLogic(int selection, Inventory inventory) {
		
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
				itemAction(inventory); 
				break;
				
			default: System.out.println("Opción no válida.");
		}
		
		return action;
		
	}
	

	
	public PlayerAction playerLogic(Inventory inventory) {
		int selection = menuSelection();
		return menuLogic(selection, inventory);
	}
	
	public PlayerAction attackAction() {
		
		System.out.println("Elegiste atacar.");
		this.action = new AttackBase(95, 1);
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
	
	public PlayerAction itemAction(Inventory inventory) {
		
		System.out.println("Elegiste usar algo de tu inventario.");
		inventory.menuInventory();
		
		this.action = new ItemAction();
		return action;
		
	}
	
}
