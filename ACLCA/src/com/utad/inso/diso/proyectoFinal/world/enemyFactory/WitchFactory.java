package com.utad.inso.diso.proyectoFinal.world.enemyFactory;

import java.util.*;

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

public class WitchFactory implements EnemyFactory{

	@Override
	public Weapon createWeapon() {
		return new NoWeapon();
	}

	@Override
	public ArrayList<BodyPart> createEssentialBP() {
		ArrayList<BodyPart> essentialBP = new ArrayList<BodyPart>();
		//(float hitRate, float dmg)
		essentialBP.add(new Head("Cabeza de la bruja", 30, 0f, 2f, 0f, 40, new NoWeapon(), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		return essentialBP;
	}

	@Override
	public ArrayList<BodyPart> createMiscBP() {
		ArrayList<BodyPart> miscBP = new ArrayList<BodyPart>();
		//(float dmg, int hitRate, WeaponType weapontype);
		miscBP.add(new Arm("Brazo derecha", 10, 0f, 5f, 0f, 20, new Wand(2f, 80, WeaponType.POISON), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		miscBP.add(new Arm("Brazo izquierda", 10, 0f, 5f, 0f, 20, new Dagger(2f, 85, WeaponType.POISON), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		return miscBP;
	}

	@Override
	public ArrayList<BodyPart> createBalanceBP() {
		ArrayList<BodyPart> balanceBP = new ArrayList<BodyPart>();
		balanceBP.add(new Legs("Piernas", 15, 0f, 5f, 0f, 10, new NoWeapon(), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		return balanceBP;
	}

	@Override
	public BaseEnemy createEnemy() {
		//(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
		//EnemyAction action, CharacterState currentState, ArrayList<BodyPart> essentialBP,
		//ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP)
		
		//BaseEnemy(String name, int maxHp, float dmg, float def, float agility, int dodgeChance,
		//Weapon weapon, AttackAction attackAction, EnemyAction enemyAction, CharacterState currentState,
		//ArrayList<BodyPart> essentialBP, ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP)
		return new Witch("Bruja Piruja", 100, 0f, 20f, 0f, 20, this.createWeapon(), new AttackBase(100f, 5f), null, new NormalState(), this.createEssentialBP(), this.createMiscBP(), this.createBalanceBP());
	}

}
