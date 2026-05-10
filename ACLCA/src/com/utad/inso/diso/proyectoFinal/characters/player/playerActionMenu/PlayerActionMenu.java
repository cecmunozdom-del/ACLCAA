package com.utad.inso.diso.proyectoFinal.characters.player.playerActionMenu;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;
import com.utad.inso.diso.proyectoFinal.characters.player.playerActionMenu.menuStrategy.*;

public class PlayerActionMenu {

	private Scanner sc;
	private MenuStrategy menuStrategy = new TurnMenu();;
	
	public PlayerActionMenu() {
		sc = GameController.getInstance().getScanner();
	}
	
	public void setStrategy(MenuStrategy menuStrategy) {
		this.menuStrategy = menuStrategy;
		
	}
	
	
	
	//MENÚ DE TURNO PLAYER
	
	//le pasamos el player en vez de guardarlo en la clase porque si no 
	//tendríamos el player cuando se construyó, sin decorators
	public void playerLogic(Player player) {
		setStrategy(new TurnMenu()); //estrategia -> menú de turno
		int selection = menuStrategy.showMenu(player);
		menuLogic(selection, player);
	}
		

	private void menuLogic(int selection, Player player) {
		
		switch(selection) {
			
			case 1 :  
				attackAction(player);
				break;
			
			case 2 :  
				defenceAction(player); 
				break;
				
			case 3 :  
				analyzeAction(player); 
				break;
				
			case 4 :  
				itemAction(player); 
				break;
				
			default: System.out.println("Opción no válida.");
		}
		
	}
	
	
	//Tipos de acciones que salen de este menú:
	private void defenceAction(Player player) {
		
		System.out.println("Elegiste defenderte.");
		player.setPlayerAction(new GuardAction());
		
	}
	
	private void analyzeAction(Player player) {
		
		System.out.println("Elegiste analizar al enemigo.");
		player.setPlayerAction(new AnalyzeAction());
		
	}
	
	private void itemAction(Player player) {
		
		System.out.println("Elegiste usar algo de tu inventario.");
		player.getInventory().menuInventory();
		
		player.setPlayerAction(new ItemAction());
		
	}
	
	
	private void attackAction(Player player) {
		
		System.out.println("Elegiste atacar.");
		//se settea su ataque decorado
		player.setPlayerAction(attackMenuLogic(player)); 
				
	}
	
	
	
	private AttackAction attackMenuLogic(Player player) {
		
		setStrategy(new AttackMenu()); //estrategia -> menú de tipos de ataque
		int selection = menuStrategy.showMenu(player);
		if(selection == 0) playerLogic(player); //opción de volver atrás //TODO 
		return player.getAttackAction().findAttack(selection);
		
	}
	
	
	
	
	//MENÚ PARA BODYPARTS
		//este método devuelve qué bodypart queremos atacar si tenemos un attackAction, si no devuelve el enemy tal cual
		public Enemy chooseAffectedBP(Player player, BaseEnemy enemy) {
			
			//ELEGIR TIPO DE PARTES DEL CUERPO
			setStrategy(new BodyPartsMenu()); //estrategia -> menú de body parts
			
			if(!(player.getPlayerAction() instanceof AttackAction)) return enemy;
			else {

				int selection = menuStrategy.showMenu(player);
				ArrayList<BodyPart> selectedList = null;
				
				
				switch (selection){
					
					case 1:
						selectedList = enemy.getEssentialBP();
						break;
						
					case 2:
						selectedList = enemy.getMiscBP();
						break;
						
					case 3:
						selectedList = enemy.getBalanceBP();
						break;
						
				}
				
				
				if (selectedList == null || selectedList.isEmpty()) {
					return enemy;
				}
				
				
				//ELEGIR QUÉ BODY PART
				int option = 0;
				do {
					enemy.showBodyParts(selectedList);
					System.out.println("Elige: ");
					option = sc.nextInt();
				}while (option < 0 || option > selectedList.size());
				
				if(option == 0) playerLogic(player); //opción de volver atrás
				return selectedList.get(option - 1);
				
			}
			
		}
		

	
}
