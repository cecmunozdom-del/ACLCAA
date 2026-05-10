package com.utad.inso.diso.proyectoFinal.enemyFactory.concreteEnemyFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon.*;
import com.utad.inso.diso.proyectoFinal.enemyFactory.*;

public class SlimeFactory implements EnemyFactory{
	
	@Override
	public Weapon createWeapon(WeaponType weaponType) {
		return new SlimeBall(5, 100, weaponType);
	}

	@Override
	public ArrayList<BodyPart> createEssentialBP(WeaponType weaponType) {
		ArrayList<BodyPart> essentialBP = new ArrayList<BodyPart>();
		return essentialBP;
	}

	@Override
	public ArrayList<BodyPart> createMiscBP(WeaponType weaponType) {
		ArrayList<BodyPart> miscBP = new ArrayList<BodyPart>();
		return miscBP;
	}

	@Override
	public ArrayList<BodyPart> createBalanceBP(WeaponType weaponType) {
		ArrayList<BodyPart> balanceBP = new ArrayList<BodyPart>();
		return balanceBP;
	}

	@Override
	public BaseEnemy createEnemy(WeaponType weaponType) {
		return new Slime("Slime", 30, 5f, 5f, 20f, 5, this.createWeapon(weaponType), new AttackBase(100f, 5f), null, new NormalState(), this.createEssentialBP(weaponType), this.createMiscBP(weaponType), this.createBalanceBP(weaponType));
	}

}
