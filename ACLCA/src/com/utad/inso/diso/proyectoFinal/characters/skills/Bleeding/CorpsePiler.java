package com.utad.inso.diso.proyectoFinal.characters.skills.Bleeding;

import com.utad.inso.diso.proyectoFinal.Calculator;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class CorpsePiler extends Skills{

	public CorpsePiler(AttackAction base, float dmg, float hitRate, float effectRate) {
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
//Tier 2
//dmg: 30
//hitRate 95
//effectRate 60