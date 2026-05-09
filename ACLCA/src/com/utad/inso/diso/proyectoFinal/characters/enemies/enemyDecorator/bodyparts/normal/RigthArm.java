package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.normal;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class RigthArm extends BodyPart{

	public RigthArm(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			AttackAction attackAction, CharacterState currentState, EnemyAction enemyAction) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, attackAction, currentState, enemyAction);
		// TODO Auto-generated constructor stub
	}



}
