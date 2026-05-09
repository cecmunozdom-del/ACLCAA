package com.utad.inso.diso.proyectoFinal.characters.actions.attackActions;

import java.util.Random;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.PoisonState;

public class GasSegregation extends AttackDecorator{

	public GasSegregation(AttackAction base, float dmg, float hitRate, float effectRate) {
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
			System.out.println(you.getName() + " se ha quemado");
			other.setState(new PoisonState());
		}
		other.takeDmg(dmg / other.getDef());
	}
	
	public AttackAction getBase() {
		return this.base;
	}

}
