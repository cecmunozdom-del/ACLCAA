package com.utad.inso.diso.proyectoFinal.characters.skills;


import com.utad.inso.diso.proyectoFinal.Calculator;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackDecorator;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public abstract class Skills extends AttackDecorator{

	public Skills(AttackAction base, float dmg, float hitRate, float effectRate) {
		super(base, dmg, hitRate, effectRate);
	}
	
	
	public void execute(Character you, Character other) {
		Calculator calc = Calculator.getInstance();
		calc.attackLogic(this, you, other);
	}
	
	public void applyState(Character other) {
		other.setState(null);
	}

}
