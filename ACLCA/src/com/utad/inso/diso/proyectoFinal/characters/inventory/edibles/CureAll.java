package com.utad.inso.diso.proyectoFinal.characters.inventory.edibles;

import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class CureAll extends Edible{

	@Override
	public Player applyEffect(Player player) {
		// TODO Auto-generated method stub
		player.getState().handle(new NormalState(), player);
		return player;
	}

}
