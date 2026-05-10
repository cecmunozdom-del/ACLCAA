package com.utad.inso.diso.proyectoFinal.characters.player.playerActionMenu.menuStrategy;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class TurnMenu implements MenuStrategy {

	@Override
	public int showMenu(Player player) {
		
		Scanner sc = GameController.getInstance().getScanner();
		
		int selection = 0;
		
		do {
			System.out.println("✧･ﾟ: *✧･ﾟ:* 𓆩 T U   T U R N O 𓆪 *:･ﾟ✧*:･ﾟ✧");
			System.out.println("1 - Atacar \n2 - Defender \n3 - Analizar \n4 - Usar");
			System.out.println("Elige tu acción: ");
			selection = sc.nextInt();
		}while(selection < 1 || selection > 4);		
		
		return selection;
	}

}
