package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyBehaviour;

import com.utad.inso.diso.proyectoFinal.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;

public class AgroBehaviour implements EnemyBehaviour{

	
	@Override
	public void handle(BaseEnemy base) {
		if((base.getCurrentHP() / base.getMaxHp()) < 0.3f) base.setAttackBehaviour(new DefBehaviour());
		
	}

	@Override
	public void setCombatActions(BaseEnemy base) {
		
		Calculator calc = Calculator.getInstance();
		
		for(BodyPart mbp : base.getMiscBP()) {
			mbp.setEnemyAction(calc.chooseAttack(base.getAttackAction()));
			System.out.println(mbp.getEnemyAction());
		}
		
		for(BodyPart ebp : base.getEssentialBP()) {
			ebp.setEnemyAction(calc.chooseAttack(base.getAttackAction()));
		}
		
		for(BodyPart bbp : base.getBalanceBP()) {
			bbp.setEnemyAction(calc.chooseAttack(base.getAttackAction()));
		}
	}


}
