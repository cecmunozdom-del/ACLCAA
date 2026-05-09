package com.utad.inso.diso.proyectoFinal.world.factoryEnemy;

import java.util.ArrayList;

import com.utad.inso.diso.proyectoFinal.characters.actions.EnemyAction;
import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackBase;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.CharacterState;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.NormalState;
import com.utad.inso.diso.proyectoFinal.characters.enemies.Enemy;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases.LightElf;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.normal.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;
import com.utad.inso.diso.proyectoFinal.characters.weapons.WeaponType;
import com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.GeneralWeapon.Bow;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyState.*;


public class LightElfFactory implements EnemyFactory{

	@Override
	public Weapon createWeapon() {
		return new NoWeapon();
	}

	//(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
	//		EnemyAction action, CharacterState currentState) 	
	@Override
	public ArrayList<BodyPart> createEssentialBP() {
		ArrayList<BodyPart> essentialBP = new ArrayList<BodyPart>();
		//(float hitRate, float dmg)
		essentialBP.add(new Head("Cabeza elfica", 0, 0f, 0f, 0f, 0, new NoWeapon(), new AttackBase(0f, 0f), new NormalState(), null));
		return essentialBP;
	}

	@Override
	public ArrayList<BodyPart> createMiscBP() {
		ArrayList<BodyPart> miscBP = new ArrayList<BodyPart>();
		//(float dmg, int hitRate, WeaponType weapontype);
		miscBP.add(new Arm("Brazo izquierdo y derecho", 10, 10f, 10f, 0f, 30, new Bow(10f, 90, WeaponType.LIGHT), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0, 0)));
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
		return new LightElf("Elfo deslumbrante", 50, 0f, 20f, 30f, 30, this.createWeapon(), new AttackBase(100f, 5f), new DefenseAction(), new NormalState(), this.createEssentialBP(), this.createMiscBP(), this.createBalanceBP());
	}

}
