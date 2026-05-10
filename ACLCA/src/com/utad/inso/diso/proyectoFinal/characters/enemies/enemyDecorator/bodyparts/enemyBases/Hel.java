package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Hel extends BaseEnemy{


	public Hel(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			AttackAction attackAction, EnemyAction enemyAction, CharacterState currentState,
			ArrayList<BodyPart> essentialBP, ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, attackAction, enemyAction, currentState, essentialBP, miscBP,
				balanceBP);
		// TODO Auto-generated constructor stub
	}

	public String getEnemyDescription() {
		return super.getEnemyDescription() + "la reina de los muertos.\n"
				+ "Mitad viva mitad muerta, con solo verla casi puedes sentir cómo te pudres.\n"
				+ "Una diosa nórdica, con habilidades fuera de tu entendimiento.\n"
				+ "En cada brazo se alza una espada descomunal, en el pecho de la diosa puedes\n"
				+ "sentir que surge un gran poder, en su espalda puedes apreciar unas alas.\n";	
	}
	
	public void setEnemyDescription(String description) {
		this.description = description;
	}	
}
