package com.utad.inso.diso.proyectoFinal.characters.actions;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.player.Player;

public class GuardAction implements PlayerAction{

	@Override
	public void execute(Character you, Character other) {
		// TODO Auto-generated method stub
		
		Player player = ((Player)you);
		
		player = new GuardDecorator(player);
	}

}
