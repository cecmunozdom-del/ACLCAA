package com.utad.inso.diso.proyectoFinal.characters.skills.Fire;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class RoilingMagma extends Skills{

	public RoilingMagma(AttackAction base) {
		super(base, 40, 95, 80);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new BurningState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}

}

//Tier 2
//dmg: 40
//hitRate 95
//effectRate 80