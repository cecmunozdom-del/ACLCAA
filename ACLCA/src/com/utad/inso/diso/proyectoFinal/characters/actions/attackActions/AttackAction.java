package com.utad.inso.diso.proyectoFinal.characters.actions.attackActions;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public abstract class AttackAction implements CombatAction{

	public void execute(Character you, Character other) {
		// TODO Auto-generated method stub
		you.getWeapon().attack(you, other);
	}
	
	public abstract void printSkill(int posicion);

}
