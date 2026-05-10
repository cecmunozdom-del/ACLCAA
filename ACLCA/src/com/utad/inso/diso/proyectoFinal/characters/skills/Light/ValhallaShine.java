package com.utad.inso.diso.proyectoFinal.characters.skills.Light;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class ValhallaShine extends Skills{

	public ValhallaShine(AttackAction base) {
		super(base, 110, 70, 100);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new BlindState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}

//Tier 3
//dmg: 110
//hitRate 70
//effectRate 100