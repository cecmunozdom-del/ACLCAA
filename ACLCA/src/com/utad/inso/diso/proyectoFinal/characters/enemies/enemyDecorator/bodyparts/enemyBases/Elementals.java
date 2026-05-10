package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Elementals extends BaseEnemy{
	

	public Elementals(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			AttackAction attackAction, EnemyAction enemyAction, CharacterState currentState,
			ArrayList<BodyPart> essentialBP, ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, attackAction, enemyAction, currentState, essentialBP, miscBP,
				balanceBP);
		// TODO Auto-generated constructor stub
	}

	public String getEnemyDescription() {
		return super.getEnemyDescription() + "un espíritu guardián de este mundo.\n"
				+ "Con un aspecto indecriptible para la comprensión de un humano aparte\n"
				+ "de una composición elemental.\n "
				+ "\n Un enemigo temible que no parece tener ningun aspecto a su contra.\n"
				+ "Por lo poco que puedes comprender, puedes apreciar una especie de forma\n"
				+ "semi humana, en el centro se encuentra una piedra.\n";	
	}
	
	public void setEnemyDescription(String description) {
		this.description = description;
	}
	
}
