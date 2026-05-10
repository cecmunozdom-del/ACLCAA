package com.utad.inso.diso.proyectoFinal.characters.skills.Light;

import com.utad.inso.diso.proyectoFinal.Calculator;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class ValhallaShine extends Skills{

	public ValhallaShine(AttackAction base, float dmg, float hitRate, float effectRate) {
		super(base, dmg, hitRate, effectRate);
	}
	
	@Override
	public void execute(Character you, Character other, CharacterState state) {
		Calculator calc = Calculator.getInstance();
		calc.attackLogic(base, you, other);
	}
	
	public void applyState(Character you, Character other) {
		super.execute(you, other, new BlindState());
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}

//Tier 3
//dmg: 110
//hitRate 70
//effectRate 100