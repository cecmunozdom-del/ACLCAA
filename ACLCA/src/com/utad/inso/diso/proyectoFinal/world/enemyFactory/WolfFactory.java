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

public class WolfFactory implements EnemyFactory {

	@Override
	public Weapon createWeapon() {
		return new Jaws(5, 95, WeaponType.NORMAL);
	}
	
	/*
	public BodyPart(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, 
			Weapon weapon, AttackAction attackAction, CharacterState currentState, EnemyAction enemyAction) {
		*/

	@Override
	public ArrayList<BodyPart> createEssentialBP() {
		ArrayList<BodyPart> essentialBP = new ArrayList<BodyPart>();
		
		essentialBP.add(new Head("Cabeza del lobo", 50, 10f, 2f, 0f, 40, createWeapon(), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		return essentialBP;
	}

	@Override
	public ArrayList<BodyPart> createMiscBP() {
		ArrayList<BodyPart> miscBP = new ArrayList<BodyPart>();
		
		miscBP.add(new Arm("Pata delantera derecha", 10, 0f, 5f, 0f, 15, new Claw(5f, 80, WeaponType.NORMAL), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		miscBP.add(new Arm("Pata delantera izquierda", 10, 0f, 5f, 0f, 15, new Claw(5f, 80, WeaponType.NORMAL), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		return miscBP;
	}

	@Override
	public ArrayList<BodyPart> createBalanceBP() {
		ArrayList<BodyPart> balanceBP = new ArrayList<BodyPart>();
		balanceBP.add(new Legs("Patas traseras del lobo", 0, 5f, 0f, 0f, 10, new NoWeapon(), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		return balanceBP;
	}

	//@Override
	public BaseEnemy createEnemy() {
		return new Wolf("Lobo", 100, 0f, 40f, 0f, 10, this.createWeapon(), new AttackBase(0f, 0f), null, new NormalState(), this.createEssentialBP(), this.createMiscBP(), this.createBalanceBP());
	}

}
