package com.utad.inso.diso.proyectoFinal.characters.skills.Fire;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class FlamesOfHelheim extends Skills{

	public FlamesOfHelheim(AttackAction base) {
		super(base, 100, 75, 80);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new BurningState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}

//Tier 3
//dmg: 100
//hitRate 75
//effectRate 80