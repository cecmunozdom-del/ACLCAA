package com.utad.inso.diso.proyectoFinal.enemyFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public interface EnemyFactory {
	public Weapon createWeapon(WeaponType weaponType);
	public ArrayList<BodyPart> createEssentialBP(WeaponType weaponType);
	public ArrayList<BodyPart> createMiscBP(WeaponType weaponType);
	public ArrayList<BodyPart> createBalanceBP(WeaponType weaponType);
	public BaseEnemy createEnemy(WeaponType weaponType);
}
