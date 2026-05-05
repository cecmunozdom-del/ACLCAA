package com.utad.inso.diso.proyectoFinal.characters.actions.attackActions;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class Combustion extends AttackDecorator{

	public Combustion(AttackAction base, float dmg) {
		super(base, dmg);
		// TODO Auto-generated constructor stub
	}
	
	public void execute(Character you, Character other) {
		// TODO Auto-generated method stub
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	
	public void printSkill(int posicion) {
		System.out.println(posicion + ". Combustion");
		posicion++;
		base.printSkill(posicion);
	}

}
