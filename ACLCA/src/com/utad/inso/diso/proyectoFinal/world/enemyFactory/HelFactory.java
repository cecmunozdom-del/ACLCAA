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

public class HelFactory implements EnemyFactory{

	@Override
	public Weapon createWeapon() {
		return new Wings(0f, 0, WeaponType.ROTTEN);
	}

	//(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
	//		EnemyAction action, CharacterState currentState) 	
	@Override
	public ArrayList<BodyPart> createEssentialBP() {
		ArrayList<BodyPart> essentialBP = new ArrayList<BodyPart>();
		//(float hitRate, float dmg)
		essentialBP.add(new Head("Cabeza de la Reina del Inframundo", 0, 0f, 0f, 0f, 0, new Voice(0, 0, WeaponType.ROTTEN), new AttackBase(0f, 0f), new NormalState(), null));
		return essentialBP;
	}

	@Override
	public ArrayList<BodyPart> createMiscBP() {
		ArrayList<BodyPart> miscBP = new ArrayList<BodyPart>();
		//(float dmg, int hitRate, WeaponType weapontype);
		miscBP.add(new Arm("Brazo derecho de la Reina del Inframundo", 0, 0f, 0f, 0f, 0, new Sword(0f, 0, WeaponType.ROTTEN), new AttackBase(0f, 0f), new NormalState(), null));
		miscBP.add(new Arm("Brazo izquierda de la Reina del Inframundo", 0, 0f, 0f, 0f, 0, new Sword(0f, 0, WeaponType.ROTTEN), new AttackBase(0f, 0f), new NormalState(), null));
		return miscBP;
	}

	@Override
	public ArrayList<BodyPart> createBalanceBP() {
		ArrayList<BodyPart> balanceBP = new ArrayList<BodyPart>();
		balanceBP.add(new Legs("Las piernas de la Reina del Inframundo", 0, 0f, 0f, 0f, 0, new Claw(0f, 0, WeaponType.ROTTEN), new AttackBase(0f, 0f), new NormalState(), null));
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
		return new Hel("Hel, la Reina del Inframundo", 0, 0f, 0f, 0f, 0, this.createWeapon(), new AttackBase(0f, 0f), null, new NormalState(), this.createEssentialBP(), this.createMiscBP(), this.createBalanceBP());
	}

}
