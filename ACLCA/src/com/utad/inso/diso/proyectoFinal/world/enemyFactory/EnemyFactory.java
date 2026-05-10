package com.utad.inso.diso.proyectoFinal.world.enemyFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public interface EnemyFactory {
	//(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
	//EnemyAction action, CharacterState currentState, ArrayList<BodyPart> essentialBP,
	//ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP, String descripction)
	public Weapon createWeapon(WeaponType weaponType);
	public ArrayList<BodyPart> createEssentialBP(WeaponType weaponType);
	public ArrayList<BodyPart> createMiscBP(WeaponType weaponType);
	public ArrayList<BodyPart> createBalanceBP(WeaponType weaponType);
	public BaseEnemy createEnemy(WeaponType weaponType);
}
