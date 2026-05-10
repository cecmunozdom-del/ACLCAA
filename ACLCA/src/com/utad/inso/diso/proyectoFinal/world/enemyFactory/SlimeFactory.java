package com.utad.inso.diso.proyectoFinal.world.enemyFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon.*;

public class SlimeFactory implements EnemyFactory{
	
	@Override
	public Weapon createWeapon() {
		return new SlimeBall(5, 100, WeaponType.NORMAL);
	}

	@Override
	public ArrayList<BodyPart> createEssentialBP() {
		ArrayList<BodyPart> essentialBP = new ArrayList<BodyPart>();
		return essentialBP;
	}

	@Override
	public ArrayList<BodyPart> createMiscBP() {
		ArrayList<BodyPart> miscBP = new ArrayList<BodyPart>();
		return miscBP;
	}

	@Override
	public ArrayList<BodyPart> createBalanceBP() {
		ArrayList<BodyPart> balanceBP = new ArrayList<BodyPart>();
		return balanceBP;
	}

	@Override
	public BaseEnemy createEnemy() {
		return new Slime("Slime", 30, 5f, 5f, 20f, 5, this.createWeapon(), new AttackBase(100f, 5f), null, new NormalState(), this.createEssentialBP(), this.createMiscBP(), this.createBalanceBP());
	}
	
	public Weapon createWeapon(WeaponType weaponType) {
		return new SlimeBall(5, 100, weaponType);
	}
	
	public BaseEnemy createEnemy(WeaponType weaponType) {
		return new Slime("Slime", 30, 5f, 5f, 20f, 5, this.createWeapon(weaponType), new AttackBase(100f, 5f), null, new NormalState(), this.createEssentialBP(), this.createMiscBP(), this.createBalanceBP());
	}

}
