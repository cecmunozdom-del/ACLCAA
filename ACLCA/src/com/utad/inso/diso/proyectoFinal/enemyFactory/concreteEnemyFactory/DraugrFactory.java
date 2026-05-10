package com.utad.inso.diso.proyectoFinal.enemyFactory.concreteEnemyFactory;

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
import com.utad.inso.diso.proyectoFinal.enemyFactory.*;

public class DraugrFactory implements EnemyFactory {

	@Override
	public Weapon createWeapon(WeaponType weaponType ) {
		return new NoWeapon();
	}

	//(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
	//		EnemyAction action, CharacterState currentState) 	
	@Override
	public ArrayList<BodyPart> createEssentialBP(WeaponType weaponType) {
		ArrayList<BodyPart> essentialBP = new ArrayList<BodyPart>();
		//(float hitRate, float dmg)
		essentialBP.add(new Head("Cabeza de Draugr", 30, 2f, 20f, 0f, 25, new Jaws(5, 85, weaponType), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		return essentialBP;
	}


	@Override
	public ArrayList<BodyPart> createMiscBP(WeaponType weaponType) {
		ArrayList<BodyPart> miscBP = new ArrayList<BodyPart>();
		//(float dmg, int hitRate, WeaponType weapontype);
		miscBP.add(new Arm("Brazo derecha", 20, 20f, 10f, 0f, 15, new Sword(5f, 85, weaponType), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		miscBP.add(new Arm("Brazo izquierda", 20, 20f, 10f, 0f, 15, new Fist(10f, 85, weaponType), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		return miscBP;
	}

	@Override
	public ArrayList<BodyPart> createBalanceBP(WeaponType weaponType) {
		ArrayList<BodyPart> balanceBP = new ArrayList<BodyPart>();
		balanceBP.add(new Legs("Piernas", 15, 0f, 5f, 0f, 5, new NoWeapon(), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		return balanceBP;
	}
	
	@Override
	public BaseEnemy createEnemy(WeaponType weaponType) {
		return new Draugr("Draugr", 50, 0f, 25f, 0f, 10, new NoWeapon(), new AttackBase(0f, 0f), null, new NormalState(), this.createEssentialBP(weaponType), this.createMiscBP(weaponType), this.createBalanceBP(weaponType));
	}
}
