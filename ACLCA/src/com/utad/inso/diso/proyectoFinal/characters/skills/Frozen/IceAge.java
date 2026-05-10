package com.utad.inso.diso.proyectoFinal.characters.skills.Frozen;


import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;

public class IceAge extends Skills{

	public IceAge(AttackAction base) {
		super(base, 100, 75, 80);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new FrozenState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}

}

//Tier 3
//dmg: 100
//hitRate 75
//effectRate 80