package com.utad.inso.diso.proyectoFinal.characters.inventory.edibles;

import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.decorators.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class StrengthEdible extends Edible {

	@Override
	public Player applyEffect(Player player) {
		return new StrengthDecorator(player);
	}
	
	
}
