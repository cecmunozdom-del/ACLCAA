package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyState;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;

public class DefState implements EnemyState{

	@Override
	public void handle(BaseEnemy base) {
		if((base.getCurrentHP() / base.getMaxHp()) > 0.3f) base.setAttackState(new AgroState());
		
	}

	@Override
	public void setCombatActions(BaseEnemy base) {
		// TODO Auto-generated method stub
		
	}

}
