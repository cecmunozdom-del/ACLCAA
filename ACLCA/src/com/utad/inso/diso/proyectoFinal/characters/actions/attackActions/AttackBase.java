package com.utad.inso.diso.proyectoFinal.characters.actions.attackActions;
import com.utad.inso.diso.proyectoFinal.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;


public class AttackBase extends AttackAction{

	public AttackBase(float hitRate, float dmg) {
		super(hitRate, dmg, 0);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void printSkill() {
		// TODO Auto-generated method stub
			System.out.println(1 + ". Ataque Base" );
	}

	@Override
	public AttackAction findAttack(int pos) {
		return this;
	}
	
	public void applyState(Character you, Character other) {
		other.setState(you.getWeapon().getWeaponType().getState());
		
	}
		
}
