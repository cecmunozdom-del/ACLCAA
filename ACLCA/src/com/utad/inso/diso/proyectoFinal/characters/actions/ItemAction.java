package com.utad.inso.diso.proyectoFinal.characters.actions;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.edibles.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class ItemAction implements PlayerAction {

	@Override
	public void execute(Character you, Character other) {
		// TODO Auto-generated method stub
		
		PlayerBase player = ((PlayerBase)you);

		Inventory inv = player.getInventory(); //TODO: ¿qué opinamos del cast?
		int option = inv.menuInventory();

	    switch(option) {
	    	case 1:
	            
            break;
	    	
	    case 2:
            player.changeWeapon(); //TODO: ¿qué opinamos del cast?
            break;
            
	    }
			
			
	}

}
