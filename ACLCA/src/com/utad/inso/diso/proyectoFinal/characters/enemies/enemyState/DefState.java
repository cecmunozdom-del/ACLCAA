package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyState;

import com.utad.inso.diso.proyectoFinal.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;

public class DefState implements EnemyState{

	@Override
	public void handle(BaseEnemy base) {
		if((base.getCurrentHP() / base.getMaxHp()) > 0.3f) base.setAttackState(new AgroState());
		
	}

	@Override
	public void setCombatActions(BaseEnemy base) {
		
		


		Calculator calc = Calculator.getInstance();
		
		for(BodyPart mbp : base.getMiscBP()) {
			if(calc.rngCalculator(100, 30)) {
				mbp.setCombatAction(new DefenseAction());
			}
			else {
				mbp.setCombatAction(mbp.getAttackAction());
			}
		}
		
		for(BodyPart ebp : base.getEssentialBP()) {
			if(calc.rngCalculator(100, 30)) {
				ebp.setCombatAction(new DefenseAction());
			}
			else {
				ebp.setCombatAction(ebp.getAttackAction());
			}
		}
		
		for(BodyPart bbp : base.getBalanceBP()) {
			if(calc.rngCalculator(100, 30)) {
				bbp.setCombatAction(new DefenseAction());
			}
			else {
				bbp.setCombatAction(bbp.getAttackAction());
			}
		}
		
		
	}

}
