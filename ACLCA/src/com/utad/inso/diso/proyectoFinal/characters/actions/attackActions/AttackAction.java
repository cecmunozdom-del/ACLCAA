package com.utad.inso.diso.proyectoFinal.characters.actions.attackActions;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public abstract class AttackAction implements PlayerAction, EnemyAction{

	public void execute(Character you, Character other) {
		// TODO Auto-generated method stub
		you.getWeapon().attack(you, other);
	}
	
	public abstract void printSkill();
	
	public void printMenu() {
		System.out.println("----ATAQUES----");
		this.printSkill();
	}
	
	public int getPos() {
		return 1;
	}

	public abstract <T extends AttackAction> T findAttack(int pos);
	

}
