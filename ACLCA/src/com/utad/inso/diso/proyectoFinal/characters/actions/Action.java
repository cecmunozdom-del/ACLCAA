package com.utad.inso.diso.proyectoFinal.characters.actions;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public interface Action {
	//en el you le pasamos la propia persona (this), y en other a quien pega
	public void execute(Character you, Character other); 

}
