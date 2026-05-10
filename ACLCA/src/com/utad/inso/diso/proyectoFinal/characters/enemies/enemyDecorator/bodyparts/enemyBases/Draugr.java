package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Draugr extends BaseEnemy{


	public Draugr(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			AttackAction attackAction, EnemyAction enemyAction, CharacterState currentState,
			ArrayList<BodyPart> essentialBP, ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, attackAction, enemyAction, currentState, essentialBP, miscBP,
				balanceBP);
		// TODO Auto-generated constructor stub
	}
	public String enemyDescription() {
		return super.getEnemyDescription() + "un guerrero caído.\n"
				+ "El olor a putrefacción es nauseabundo así como su aspecto.\n "
				+ "Un enemigo de fuerza sobre humana, aunque lentos y no muy resistentes.\n"
				+ "Ante la apariencia descompuesta del Draugr, puedes observar cómo su\n"
				+ "hinchado brazo derecho sujeta una espada.\n";
	}
	public void setEnemyDescription(String description) {
		this.description = description;
	}
}
