package com.utad.inso.diso.proyectoFinal.characters.actions;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class GuardAction implements Action{

	@Override
	public void execute(Character you, Character other) {
		you.setDef(you.getDef()+30);
	}

}
