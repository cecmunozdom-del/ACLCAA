package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Slime extends BaseEnemy{
	
	public Slime(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			AttackAction attackAction, EnemyAction enemyAction, CharacterState currentState,
			ArrayList<BodyPart> essentialBP, ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, attackAction, enemyAction, currentState, essentialBP, miscBP,
				balanceBP);
		// TODO Auto-generated constructor stub
	}

	public String getEnemyDescription(String tipo) {
		return super.getEnemyDescription() + " una pequeña bola de baba.\n"
				+ "Un enemigo debil y pequeño.\n"
				+ "El slime parece burbujear listo para atacar.\n";	
	}
	
	public void setEnemyDescription(String description) {
		this.description = description;
	}
	
	@Override
	//hacemos este override porque no tiene piernas
	protected void checkBalanceBP() {
		
	}
	
	@Override
	//hacemos este override porque no tiene partes esenciales
	protected void checkEssentialBP() {
		
	}

}
