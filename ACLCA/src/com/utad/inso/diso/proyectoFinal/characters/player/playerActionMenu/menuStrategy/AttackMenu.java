package com.utad.inso.diso.proyectoFinal.characters.player.playerActionMenu.menuStrategy;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class AttackMenu implements MenuStrategy {

	Scanner sc = new Scanner(System.in);

	@Override
	public int showMenu(Player player) {

		int selection = 0;
		
		do {
			player.getAttackAction().printMenu();
			selection = sc.nextInt();
		}while(selection < 1 || selection > player.getAttackAction().getPos());
		
		return selection;
		
	}

}
