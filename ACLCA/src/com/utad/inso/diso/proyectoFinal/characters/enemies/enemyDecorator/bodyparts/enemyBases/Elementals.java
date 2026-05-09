package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Elementals extends BaseEnemy{
	
	public Elementals(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			EnemyAction action, CharacterState currentState, ArrayList<BodyPart> essentialBP,
			ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP) {
		
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, action, currentState, essentialBP, miscBP, balanceBP);
		this.description = this.getEnemyDescription();
	}
	
	public String getEnemyDescription() {
		return super.getEnemyDescription() + "un espíritu guardián de este mundo. Con un aspecto indecriptible para la comprensión de un humano aparte de una composición elemental.\n "
				+ "\n Un enemigo temible que no parece tener ningun aspecto a su contra.\n"
				+ "Por lo poco que puedes comprender, puedes apreciar una especie de forma semi humana, en el centro se encuentra una piedra.\n";	
	}
	
	public void setEnemyDescription(String description) {
		this.description = description;
	}
	
}
