package com.utad.inso.diso.proyectoFinal.characters.skills.Frozen;


import com.utad.inso.diso.proyectoFinal.Calculator;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.CharacterState;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;

public class IceAge extends Skills{

	public IceAge(AttackAction base, float dmg, float hitRate, float effectRate) {
		super(base, dmg, hitRate, effectRate);
	}
	
	@Override
	public void execute(Character you, Character other, CharacterState state) {
		Calculator calc = Calculator.getInstance();
		calc.attackLogic(base, you, other);
	}
	
	public void applyState(Character you, Character other) {
		super.execute(you, other, new FrozenState());
	}
	
	public AttackAction getBase() {
		return this.base;
	}

}

//Tier 3
//dmg: 100
//hitRate 75
//effectRate 80