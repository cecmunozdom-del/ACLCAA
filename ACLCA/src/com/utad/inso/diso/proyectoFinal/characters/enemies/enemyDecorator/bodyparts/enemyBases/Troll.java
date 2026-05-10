package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Troll extends BaseEnemy{

	
	public Troll(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			AttackAction attackAction, EnemyAction enemyAction, CharacterState currentState,
			ArrayList<BodyPart> essentialBP, ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, attackAction, enemyAction, currentState, essentialBP, miscBP,
				balanceBP);
		// TODO Auto-generated constructor stub
	}

	public String getEnemyDescription() {
		return super.getEnemyDescription() + "una gran montaña de carne.\n"
				+ "El olor es repulsivo.\n"
				+ "Un enemigo de grandes dimensiones y con gran potencia de ataque.\n"
				+ "El troll levanta en sus manos un gran pilar, parece que depende de sus piernas para no acabar aplastado por el mismo.\n";	
	}
	
	public void setEnemyDescription(String description) {
		this.description = description;
	}

}
