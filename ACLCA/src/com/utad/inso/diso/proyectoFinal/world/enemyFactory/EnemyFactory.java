package com.utad.inso.diso.proyectoFinal.world.enemyFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public interface EnemyFactory {
	//(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
	//EnemyAction action, CharacterState currentState, ArrayList<BodyPart> essentialBP,
	//ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP, String descripction)
	public Weapon createWeapon();
	public ArrayList<BodyPart> createEssentialBP();
	public ArrayList<BodyPart> createMiscBP();
	public ArrayList<BodyPart> createBalanceBP();
	public Enemy createEnemy();
}
