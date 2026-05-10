package com.utad.inso.diso.proyectoFinal.characters.skills;

import java.util.Random;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackDecorator;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.CharacterState;

public abstract class Skills extends AttackDecorator{

	public Skills(AttackAction base, float dmg, float hitRate, float effectRate) {
		super(base, dmg, hitRate, effectRate);
	}
	
	
	public void execute(Character you, Character other) {
		Random random = new Random();
		
		if(random.nextInt(100) > hitRate) {
			System.out.println(you.getName() + " ha fallado la habilidad...");
			return;
		}

		if (random.nextInt(100) < other.getDodgeChance()) {
			System.out.println("¡¡¡" + other.getName() + " ha esquivado el ataque!!!");
			return;	
		}
		if(random.nextInt(100)<effectRate) {
			System.out.println(other.getName() + " se ha quemado");
			applyState(other);
		}
		other.takeDmg(dmg / other.getDef());
	}
	
	public void applyState(Character other) {
		other.setState(null);
	}

}
