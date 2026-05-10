package com.utad.inso.diso.proyectoFinal.characters.player.playerActionMenu.menuStrategy;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class BodyPartsMenu implements MenuStrategy {

	Scanner sc = new Scanner(System.in);
	
	@Override
	public int showMenu(Player player) {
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

}
