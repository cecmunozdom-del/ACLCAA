package com.utad.inso.diso.proyectoFinal.enemyFactory.concreteEnemyFactory;

import java.util.ArrayList;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackBase;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.NormalState;
import com.utad.inso.diso.proyectoFinal.characters.enemies.Enemy;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases.LightElf;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.normal.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;
import com.utad.inso.diso.proyectoFinal.characters.weapons.WeaponType;
import com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.GeneralWeapon.Bow;
import com.utad.inso.diso.proyectoFinal.enemyFactory.*;

public class LightElfFactory implements EnemyFactory{

	@Override
	public Weapon createWeapon(WeaponType weaponType) {
		return new Wings(25, 95, WeaponType.LIGHT);
	}
	
	@Override
	public ArrayList<BodyPart> createEssentialBP(WeaponType weaponType) {
		ArrayList<BodyPart> essentialBP = new ArrayList<BodyPart>();
		essentialBP.add(new Head("Cabeza elfica", 30, 0f, 2f, 0f, 30, new NoWeapon(), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0, 0)));
		return essentialBP;
	}

	@Override
	public ArrayList<BodyPart> createMiscBP(WeaponType weaponType) {
		ArrayList<BodyPart> miscBP = new ArrayList<BodyPart>();
		miscBP.add(new Arm("Brazo izquierdo y derecho", 10, 10f, 10f, 0f, 30, new Bow(10f, 90, WeaponType.LIGHT), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0, 0)));
		return miscBP;
	}

	@Override
	public ArrayList<BodyPart> createBalanceBP(WeaponType weaponType) {
		ArrayList<BodyPart> balanceBP = new ArrayList<BodyPart>();
		balanceBP.add(new Legs("Piernas",  10, 0f, 5f, 0f, 30, new NoWeapon(), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0, 0)));
		return balanceBP;
	}
	
	@Override
	public BaseEnemy createEnemy(WeaponType weaponType) {
		return new LightElf("Elfo deslumbrante", 50, 0f, 20f, 30f, 30, this.createWeapon(weaponType), new AttackBase(100f, 5f), new DefenseAction(), new NormalState(), this.createEssentialBP(weaponType), this.createMiscBP(weaponType), this.createBalanceBP(weaponType));
	}

}

