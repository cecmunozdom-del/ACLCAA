package com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon;


import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Horns extends Weapon{

	public Horns(float dmg, int hitRate, WeaponType weapontype) {
		super(dmg, hitRate, weapontype);
	}
	
	public String WeaponString(){
		return super.toString()+" los cuernos "+"\n";
	}
	public String WeaponGetName(){
		return "Cuernos";
	}
}
