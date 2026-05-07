package com.utad.inso.diso.proyectoFinal.characters.actions.attackActions;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;


public class AttackBase extends AttackAction{

	@Override
	public void execute(Character you, Character other) {
		// TODO Auto-generated method stub
		you.getWeapon().attack(you, other);
		
	}

	@Override
	public void printSkill() {
		// TODO Auto-generated method stub
			System.out.println(1 + ". Ataque Base" );
	}

	@Override
	public <T extends AttackAction> T findAttack(int pos) {
		return this;
	}

}
