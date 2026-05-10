package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyBehaviour;

import com.utad.inso.diso.proyectoFinal.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;

public class DefBehaviour implements EnemyBehaviour{

	@Override
	public void handle(BaseEnemy base) {
		if((base.getCurrentHP() / base.getMaxHp()) > 0.3f) base.setAttackBehaviour(new AgroBehaviour());
		
	}

	@Override
	public void setCombatActions(BaseEnemy base) {
		
		


		Calculator calc = Calculator.getInstance();
		
		for(BodyPart mbp : base.getMiscBP()) {
			if(calc.rngCalculator(100, 30)) {
				mbp.setEnemyAction(new DefenseAction());
			}
			else {
				mbp.setEnemyAction(mbp.getAttackAction());
			}
		}
		
		for(BodyPart ebp : base.getEssentialBP()) {
			if(calc.rngCalculator(100, 30)) {
				ebp.setEnemyAction(new DefenseAction());
			}
			else {
				ebp.setEnemyAction(ebp.getAttackAction());
			}
		}
		
		for(BodyPart bbp : base.getBalanceBP()) {
			if(calc.rngCalculator(100, 30)) {
				bbp.setEnemyAction(new DefenseAction());
			}
			else {
				bbp.setEnemyAction(bbp.getAttackAction());
			}
		}
		
		
	}

}
