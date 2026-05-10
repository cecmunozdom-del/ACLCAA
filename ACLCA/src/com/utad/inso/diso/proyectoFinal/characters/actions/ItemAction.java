package com.utad.inso.diso.proyectoFinal.characters.actions;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class ItemAction implements PlayerAction {

	@Override
	public void execute(Character you, Character other) {
		// TODO Auto-generated method stub
		
		Player player = ((Player)you);

		Inventory inv = player.getInventory();
		int option = inv.menuInventory();

	    switch(option) {
	    		case 1:
	    			inv.showEdibles();
		    		Edible chosenEdible = inv.chooseEdible();
		    		if(chosenEdible != null)
		    			player = chosenEdible.applyEffect(player);
		    		break;
	    	
		    case 2:
		    		inv.showWeapons();
	            player.changeWeapon();
	            break;
	            
		    default : System.out.println("Opción no válida");
	    }
			
			
	}

}
