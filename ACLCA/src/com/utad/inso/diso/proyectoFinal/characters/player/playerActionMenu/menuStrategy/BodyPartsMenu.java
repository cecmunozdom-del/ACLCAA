package com.utad.inso.diso.proyectoFinal.characters.player.playerActionMenu.menuStrategy;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class BodyPartsMenu implements MenuStrategy {
	
	@Override
	public int showMenu(Player player) {
		
		Scanner sc = GameController.getInstance().getScanner();
		
		int selected = 0;
		
		do {
			System.out.println("Elige qué tipo de parte corporal vas a atacar: ");
			System.out.println("0 - Atrás \n1 - Esencial \n2 - Miscelánea\n3 - De balance\n4 - Torso");
			selected = sc.nextInt();
		}while(selected < 1 || selected > 4);
		
		return selected;
		
	}

}
