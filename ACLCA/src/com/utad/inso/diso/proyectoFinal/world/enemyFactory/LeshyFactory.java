package com.utad.inso.diso.proyectoFinal.world.enemyFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.normal.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.GeneralWeapon.*;

public class LeshyFactory implements EnemyFactory{

	@Override
	public Weapon createWeapon() {
		return new PowerOfNature(0f, 0, WeaponType.NORMAL);
	}

	//(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
	//		EnemyAction action, CharacterState currentState) 	
	@Override
	public ArrayList<BodyPart> createEssentialBP() {
		ArrayList<BodyPart> essentialBP = new ArrayList<BodyPart>();
		//(float hitRate, float dmg)
		essentialBP.add(new Head("Cabeza de Leshy", 0, 0f, 0f, 0f, 0, new Horns(0f, 0, WeaponType.NORMAL), new AttackBase(0f, 0f), new NormalState(), null));
		return essentialBP;
	}

	@Override
	public ArrayList<BodyPart> createMiscBP() {
		ArrayList<BodyPart> miscBP = new ArrayList<BodyPart>();
		//(float dmg, int hitRate, WeaponType weapontype);
		miscBP.add(new Arm("Brazo derecha", 0, 0f, 0f, 0f, 0, new RootClaws(0f, 0, WeaponType.POISON), new AttackBase(0f, 0f), new NormalState(), null));
		miscBP.add(new Arm("Brazo izquierda", 0, 0f, 0f, 0f, 0, new RootClaws(0f, 0, WeaponType.POISON), new AttackBase(0f, 0f), new NormalState(), null));
		return miscBP;
	}

	@Override
	public ArrayList<BodyPart> createBalanceBP() {
		ArrayList<BodyPart> balanceBP = new ArrayList<BodyPart>();
		balanceBP.add(new Legs("Piernas",  0, 0f, 0f, 0f, 0, new NoWeapon(), new AttackBase(0f, 0f), new NormalState(), null));
		return balanceBP;
	}

	@Override
	public Enemy createEnemy() {
		//(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
		//EnemyAction action, CharacterState currentState, ArrayList<BodyPart> essentialBP,
		//ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP)
		
		//BaseEnemy(String name, int maxHp, float dmg, float def, float agility, int dodgeChance,
		//Weapon weapon, AttackAction attackAction, EnemyAction enemyAction, CharacterState currentState,
		//ArrayList<BodyPart> essentialBP, ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP)
		return new Leshy("Leshy", 0, 0f, 0f, 0f, 0, this.createWeapon(), new AttackBase(0f, 0f), null, new NormalState(), this.createEssentialBP(), this.createMiscBP(), this.createBalanceBP());
	}
}
