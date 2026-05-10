package com.utad.inso.diso.proyectoFinal.characters.skills.Normal;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class Peck extends Skills{

	public Peck(AttackAction base) {
		super(base, 999, 100, 100);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.setState(new DeadState());	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}

//Tier Desarrollador
//dmg: infinito
//hitRate 100