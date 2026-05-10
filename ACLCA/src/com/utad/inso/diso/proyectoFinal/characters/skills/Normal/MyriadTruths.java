package com.utad.inso.diso.proyectoFinal.characters.skills.Normal;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class MyriadTruths extends Skills{

	public MyriadTruths(AttackAction base) {
		super(base, 999, 100, 0);
	}
	
	@Override
	public void applyState(Character you, Character other) {
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}