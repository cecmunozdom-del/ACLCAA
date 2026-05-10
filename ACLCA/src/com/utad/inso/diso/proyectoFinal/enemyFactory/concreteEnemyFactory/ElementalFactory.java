package com.utad.inso.diso.proyectoFinal.enemyFactory.concreteEnemyFactory;

import java.util.ArrayList;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackBase;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.NormalState;
import com.utad.inso.diso.proyectoFinal.characters.enemies.Enemy;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.BodyPart;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.normal.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon.*;
import com.utad.inso.diso.proyectoFinal.enemyFactory.*;

public class ElementalFactory implements EnemyFactory{

	@Override
	public Weapon createWeapon(WeaponType weaponType) {
		return new ElementalPower(20f, 85, weaponType);
	}

	@Override
	public ArrayList<BodyPart> createEssentialBP(WeaponType weaponType) {
		ArrayList<BodyPart> essentialBP = new ArrayList<BodyPart>();
		essentialBP.add(new Head("Cabeza de Elemental", 60, 0f, 30f, 0f, 10, new NoWeapon(), new AttackBase(0f, 0f), new NormalState(), null));
		return essentialBP;
	}

	@Override
	public ArrayList<BodyPart> createMiscBP(WeaponType weaponType) {
		ArrayList<BodyPart> miscBP = new ArrayList<BodyPart>();
		miscBP.add(new Arm("Brazo derecha", 20, 15f, 10f, 0f, 10, new Claw(10f, 80, weaponType), new AttackBase(0f, 0f), new NormalState(), null));
		miscBP.add(new Arm("Brazo izquierda", 20, 15f, 10f, 0f, 10, new Claw(10f, 80, weaponType), new AttackBase(0f, 0f), new NormalState(), null));
		return miscBP;
	}

	@Override
	public ArrayList<BodyPart> createBalanceBP(WeaponType weaponType) {
		ArrayList<BodyPart> balanceBP = new ArrayList<BodyPart>();
		balanceBP.add(new Legs("Piernas",  20, 0f, 10f, 0f, 5, new NoWeapon(), new AttackBase(0f, 0f), new NormalState(), null));
		return balanceBP;
	}

	@Override
	public BaseEnemy createEnemy(WeaponType weaponType) {
		return new Elementals("Elemenetal ", 120, 0f, 60f, 10f, 10, this.createWeapon(weaponType), new AttackBase(0f, 0f), null, new NormalState(), this.createEssentialBP(weaponType), this.createMiscBP(weaponType), this.createBalanceBP(weaponType));
	}
}