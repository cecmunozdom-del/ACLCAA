package com.utad.inso.diso.proyectoFinal.characters.player.playerActionMenu;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class PlayerActionMenu {

	private Scanner sc;
	
	public PlayerActionMenu() {
		sc = new Scanner(System.in);
	}
	
	//le pasamos el player en vez de guardarlo en la clase porque si no 
	//tendríamos el player cuando se construyó, sin decorators
	public void playerLogic(Player player) {
		int selection = menuSelection();
		menuLogic(selection, player);
	}
	
	
	//MENÚ PARA BODYPARTS
	//este método devuelve qué bodypart queremos atacar si tenemos un attackAction, si no devuelve el enemy tal cual
	public Enemy chooseAffectedBP(Player player, BaseEnemy enemy) {
		
		if(!(player.getPlayerAction() instanceof AttackAction)) return enemy;
		else {

			int type = menuBPType();
			ArrayList<BodyPart> selectedList = null;
			
			switch (type){
				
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
			
			int option = 0;
			do {
				enemy.showBodyParts(selectedList);
				System.out.println("Elige: ");
				option = sc.nextInt();
			}while (option < 1 || option > selectedList.size());
			
			return selectedList.get(option - 1);
			
		}
		
	}
	
	private int menuBPType() {
		
		int selected = 0;
		
		do {
			System.out.println("Elige qué tipo de parte corporal vas a atacar: ");
			System.out.println("1 - Esencial");
			System.out.println("2 - Miscelánea");
			System.out.println("3 - De balance");
			selected = sc.nextInt();
		}while(selected < 1 || selected > 3);
	
		return selected;
		
	}
	
	
	//MENÚ DE TURNO PLAYER
	private int menuSelection() {
		
		int selection = 0;
		
		do {
			System.out.println("✧･ﾟ: *✧･ﾟ:* 𓆩 T U   T U R N O 𓆪 *:･ﾟ✧*:･ﾟ✧");
			System.out.println("1 - Atacar \n2 - Defender \n3 - Analizar \n4 - Usar");
			System.out.println("Elige tu acción: ");
			selection = sc.nextInt();
		}while(selection < 1 || selection > 4);
		
		return selection;
		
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
	
	//MENÚ DE TIPO DE ATAQUE
	private void attackAction(Player player) {
		
		System.out.println("Elegiste atacar.");
		//se settea su ataque decorado
		player.setPlayerAction(attackMenuLogic(player)); 
				
	}
	
	private AttackAction attackMenuLogic(Player player) {
		
		int selection = menuAttackSelection(player);
		
		return player.getAttackAction().findAttack(selection);
		
	}
	
	private int menuAttackSelection(Player player) {
		
		int selection = 0;
		
		do {
			player.getAttackAction().printMenu();
			selection = sc.nextInt();
		}while(selection < 1 || selection > player.getAttackAction().getPos());
		
		return selection;
		
	}
	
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
	
	
}
