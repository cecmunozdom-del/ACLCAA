package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class LightElf extends BaseEnemy{


	
	public LightElf(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			AttackAction attackAction, EnemyAction enemyAction, CharacterState currentState,
			ArrayList<BodyPart> essentialBP, ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, attackAction, enemyAction, currentState, essentialBP, miscBP,
				balanceBP);
		// TODO Auto-generated constructor stub
	}

	public String getEnemyDescription() {
		return super.getEnemyDescription() + "un elfo alado.\n"
				+ "Una criatura de gran belleza, que cuenta con unas grandes alas.\n"
				+ "Un enemigo temido por su agilidad pero debil a los ataques directos.\n"
				+ "El elfo te apunta desde lo lejos con su arco,\n"
				+ "sus alas parecen cada vez brillar más.\n";	
	}
	
	public void setEnemyDescription(String description) {
		this.description = description;
	}

}
