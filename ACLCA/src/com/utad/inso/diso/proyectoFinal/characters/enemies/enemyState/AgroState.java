package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyState;

import com.utad.inso.diso.proyectoFinal.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;

public class AgroState implements EnemyState{

	
	@Override
	public void handle(BaseEnemy base) {
		if((base.getCurrentHP() / base.getMaxHp()) < 0.3f) base.setAttackState(new DefState());
		
	}

	@Override
	public void setCombatActions(BaseEnemy base) {
		
		Calculator calc = Calculator.getInstance();
		
		for(BodyPart mbp : base.getMiscBP()) {
			mbp.setCombatAction(calc.chooseAttack(base.getAttackAction()));
		}
		
		for(BodyPart ebp : base.getEssentialBP()) {
			ebp.setCombatAction(calc.chooseAttack(base.getAttackAction()));
		}
		
		for(BodyPart bbp : base.getBalanceBP()) {
			bbp.setCombatAction(calc.chooseAttack(base.getAttackAction()));
		}
	}


}
