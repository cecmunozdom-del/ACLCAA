package com.utad.inso.diso.proyectoFinal.characters.skills.Fire;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class Combustion extends Skills{

	public Combustion(AttackAction base) {
		super(base, 25, 95, 80);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new BurningState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}

//Tier 1
//dmg: 25
//hitRate 95
//effectRate 80