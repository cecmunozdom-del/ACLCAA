package com.utad.inso.diso.proyectoFinal.enemyFactory.concreteEnemyFactory;


import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.normal.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon.*;
import com.utad.inso.diso.proyectoFinal.enemyFactory.*;

public class LeshyFactory implements EnemyFactory{

	@Override
	public Weapon createWeapon(WeaponType weaponType) {
		return new PowerOfNature(60f, 85, WeaponType.NORMAL);
	}

	@Override
	public ArrayList<BodyPart> createEssentialBP(WeaponType weaponType) {
		ArrayList<BodyPart> essentialBP = new ArrayList<BodyPart>();
		//(float hitRate, float dmg)
		essentialBP.add(new Head("Cabeza de Leshy", 70, 10f, 40f, 0f, 85, new Horns(30f, 85, WeaponType.NORMAL), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		return essentialBP;
	}

	@Override
	public ArrayList<BodyPart> createMiscBP(WeaponType weaponType) {
		ArrayList<BodyPart> miscBP = new ArrayList<BodyPart>();
		//(float dmg, int hitRate, WeaponType weapontype);
		miscBP.add(new Arm("Brazo derecha", 40, 20f, 20f, 0f, 85, new RootClaws(25f, 85, WeaponType.POISON), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		miscBP.add(new Arm("Brazo izquierda", 40, 20f, 20f, 0f, 85, new RootClaws(25f, 85, WeaponType.POISON), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		return miscBP;
	}

	@Override
	public ArrayList<BodyPart> createBalanceBP(WeaponType weaponType) {
		ArrayList<BodyPart> balanceBP = new ArrayList<BodyPart>();
		balanceBP.add(new Legs("Piernas",  40, 0f, 30f, 0f, 95, new NoWeapon(), new AttackBase(0f, 0f), new NormalState(), new AttackBase(0f, 0f)));
		return balanceBP;
	}

	@Override
	public BaseEnemy createEnemy(WeaponType weaponType) {
		return new Leshy("Leshy", 150, 0f, 50f, 25f, 85, this.createWeapon(weaponType), new AttackBase(0f, 0f), new AttackBase(0f, 0f), new NormalState(), this.createEssentialBP(weaponType), this.createMiscBP(weaponType), this.createBalanceBP(weaponType));
	}
}
