package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Witch extends BaseEnemy{

	public Witch(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			EnemyAction action, CharacterState currentState, ArrayList<BodyPart> essentialBP,
			ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP) {
		
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, action, currentState, essentialBP, miscBP, balanceBP);
		this.description = this.getEnemyDescription();
	}
	
	public String getEnemyDescription() {
		return super.getEnemyDescription() + "una mujer de gran belleza. La forma en la que ríe hace que te pongas en la defensiva\n"
				+ "Un enemigo cuya una cualidad resaltable son sus pociones\n"
				+ "En sus manos cuenta con varias botellas de contenido desconocido, mientras más la miras más se ríe\n";
				
	}
	
	public void setEnemyDescription(String description) {
		this.description = description;
	}

}
