package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Leshy extends BaseEnemy{
	

	public Leshy(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			EnemyAction action, CharacterState currentState, ArrayList<BodyPart> essentialBP,
			ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP) {
		
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, action, currentState, essentialBP, miscBP, balanceBP);
		this.description = this.getEnemyDescription();
	}
	
	public String getEnemyDescription() {
		return super.getEnemyDescription() + "un espíritu antiguo y poderoso. Posee un cráneo de venado como cabeza.\n"
				+ "Un enemigo de características excepcionales, no muchos de los que se lo han encontrado han vivido para contarlo.\n"
				+ "El cráneo de venado cuenta con algunas grietas antiguas,sus garras son de un inponente tamaño que podría rasgar hasta las pieles más duraderas.\n";	
	}
	
	public void setEnemyDescription(String description) {
		this.description = description;
	}

}
