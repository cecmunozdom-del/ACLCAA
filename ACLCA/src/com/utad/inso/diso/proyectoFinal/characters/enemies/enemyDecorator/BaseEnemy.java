package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class BaseEnemy extends Enemy{

	protected ArrayList<BodyPart> essentialBP;
	protected ArrayList<BodyPart> miscBP;
	protected ArrayList<BodyPart> balanceBP;
	protected String descripction;

	
	public BaseEnemy(String name, int maxHp, float dmg, float def, float agility, int dodgeChance,
			Weapon weapon, CombatAction action, CharacterState currentState,
			ArrayList<BodyPart> essentialBP, ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP, String descripction) 
	{
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, action, currentState);
		this.essentialBP = essentialBP;
		this.miscBP = miscBP;
		this.balanceBP = balanceBP;
		this.descripction = descripction;
		
	}
	
	/*
	public void turn(int turnCounter, Character other) {
		
		
		
		action.execute(this, null);
		
	}*/


}
