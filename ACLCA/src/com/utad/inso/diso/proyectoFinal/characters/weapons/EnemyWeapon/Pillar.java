package com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon;

import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Pillar extends Weapon{

	public Pillar(float dmg, int hitRate, WeaponType weapontype) {
		super(dmg, hitRate, weapontype);
	}
	
	public String WeaponString(){
		return super.toString()+" un pilar descomunal"+"\n";
	}
	public String WeaponGetName(){
		return "Pilar";
	}
}
