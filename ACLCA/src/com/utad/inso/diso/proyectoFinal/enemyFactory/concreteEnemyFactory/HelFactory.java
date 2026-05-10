package com.utad.inso.diso.proyectoFinal.enemyFactory.concreteEnemyFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.DefenseAction;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.normal.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.GeneralWeapon.*;
import com.utad.inso.diso.proyectoFinal.enemyFactory.*;

public class HelFactory implements EnemyFactory{

	@Override
	public Weapon createWeapon(WeaponType weaponType) {
		return new Wings(25f, 95, WeaponType.ROTTEN);
	}

	//(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
	//		EnemyAction action, CharacterState currentState) 	
	@Override
	public ArrayList<BodyPart> createEssentialBP(WeaponType weaponType) {
		ArrayList<BodyPart> essentialBP = new ArrayList<BodyPart>();
		//(float hitRate, float dmg)
		essentialBP.add(new Head("Cabeza de la Reina del Inframundo", 50, 20f, 30f, 0f, 95, new Voice(0, 0, WeaponType.ROTTEN), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0, 0)));
		return essentialBP;
	}

	@Override
	public ArrayList<BodyPart> createMiscBP(WeaponType weaponType) {
		ArrayList<BodyPart> miscBP = new ArrayList<BodyPart>();
		//(float dmg, int hitRate, WeaponType weapontype);
		miscBP.add(new Arm("Brazo derecho de la Reina del Inframundo", 40, 20f, 25f, 0f, 85, new Sword(80f, 85, WeaponType.ROTTEN), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0, 0)));
		miscBP.add(new Arm("Brazo izquierda de la Reina del Inframundo", 40, 20f, 25f, 0f, 85, new Sword(80f, 85, WeaponType.ROTTEN), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0, 0)));
		return miscBP;
	}

	@Override
	public ArrayList<BodyPart> createBalanceBP(WeaponType weaponType) {
		ArrayList<BodyPart> balanceBP = new ArrayList<BodyPart>();
		balanceBP.add(new Legs("Las piernas de la Reina del Inframundo", 30, 10f, 20f, 0f, 80, new Claw(10f, 80, WeaponType.ROTTEN), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0, 0)));
		return balanceBP;
	}

	@Override
	public BaseEnemy createEnemy(WeaponType weaponType) {
		//(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
		//EnemyAction action, CharacterState currentState, ArrayList<BodyPart> essentialBP,
		//ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP)
		
		//BaseEnemy(String name, int maxHp, float dmg, float def, float agility, int dodgeChance,
		//Weapon weapon, AttackAction attackAction, EnemyAction enemyAction, CharacterState currentState,
		//ArrayList<BodyPart> essentialBP, ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP)
		return new Hel("Hel, la Reina del Inframundo", 100, 0f, 30f, 150f, 95, this.createWeapon(weaponType), new AttackBase(0f, 0f), new DefenseAction(), new NormalState(), this.createEssentialBP(weaponType), this.createMiscBP(weaponType), this.createBalanceBP(weaponType));
	}

}
