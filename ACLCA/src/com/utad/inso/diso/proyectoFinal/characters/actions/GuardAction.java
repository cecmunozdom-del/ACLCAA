package com.utad.inso.diso.proyectoFinal.characters.actions;

import com.utad.inso.diso.proyectoFinal.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.player.Player;

public class GuardAction implements PlayerAction{

	@Override
	public void execute(Character you, Character other) {
		
		GameController.getInstance().decoratePlayer(GuardDecorator.class);
	}

}
