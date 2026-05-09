package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Troll extends BaseEnemy{

	public Troll(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			EnemyAction action, CharacterState currentState, ArrayList<BodyPart> essentialBP,
			ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP) {
		
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, action, currentState, essentialBP, miscBP, balanceBP);
		this.description = this.getEnemyDescription();
	}
	
	
	public String getEnemyDescription() {
		return super.getEnemyDescription() + "una gran montaña de carne. El olor es repulsivo.\n"
				+ "Un enemigo de grandes dimensiones y con gran potencia de ataque.\n"
				+ "El troll levanta en sus manos un gran pilar, parece que depende de sus piernas para no axabar aplastado por el mismo.\n";	
	}
	
	public void setEnemyDescription(String description) {
		this.description = description;
	}

}
