package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyState;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;

public class AgroState implements EnemyState{

	@Override
	public void perform(BaseEnemy base, Character character) {
		// TODO Auto-generated method stub
		//base.getCombatAction().execute(base, character);
		if(!(base.getCombatAction() instanceof AttackAction)) System.out.println();
	}

	@Override
	public void handle(BaseEnemy base) {
		// TODO Auto-generated method stub
		
	}


}
