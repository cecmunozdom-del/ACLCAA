package com.utad.inso.diso.proyectoFinal.characters.actions;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.edibles.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class ItemAction implements Action {

	@Override
	public void execute(Character you, Character other) {
		// TODO Auto-generated method stub

		Inventory inv = ((PlayerBase)you).getInventory(); //TODO: ¿qué opinamos de esto?
		int option = inv.menuInventory();

	    switch(option) {
	    	case 1:
	            Edible edible = inv.chooseEdible();
	
	            if(edible != null) {
	                edible.use(((PlayerBase)you));
	            }
            break;
	    	
	    case 2:
            PlayerWeapons weapon = inv.choosePlayerWeapon();
	            if(weapon != null) {
	            	((PlayerBase)you).setWeapon(weapon);
	            }
            break;
	    }
			
			
	}

}
