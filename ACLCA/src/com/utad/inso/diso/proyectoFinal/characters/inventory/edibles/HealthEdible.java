package com.utad.inso.diso.proyectoFinal.characters.inventory.edibles;

import com.utad.inso.diso.proyectoFinal.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.decorators.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class HealthEdible extends Edible {

	@Override
	public void applyEffect(Player player) {
		GameController.getInstance().decoratePlayer(HealthDecorator.class);
	}
	
	public String toString() {
		return "Consumible de vida";
	}
	
	
	
}
