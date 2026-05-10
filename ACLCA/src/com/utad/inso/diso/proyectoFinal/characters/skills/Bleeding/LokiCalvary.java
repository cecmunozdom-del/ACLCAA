package com.utad.inso.diso.proyectoFinal.characters.skills.Bleeding;

import com.utad.inso.diso.proyectoFinal.Calculator;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class LokiCalvary extends Skills{

	public LokiCalvary(AttackAction base, float dmg, float hitRate, float effectRate) {
		super(base, dmg, hitRate, effectRate);
	}
	
	@Override
	public void execute(Character you, Character other, CharacterState state) {
		Calculator calc = Calculator.getInstance();
		calc.attackLogic(base, you, other);
	}
	
	public void applyState(Character you, Character other) {
		super.execute(you, other, new BleedingState());
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}

//Tier 3
//dmg: 90
//hitRate 75
//effectRate 30