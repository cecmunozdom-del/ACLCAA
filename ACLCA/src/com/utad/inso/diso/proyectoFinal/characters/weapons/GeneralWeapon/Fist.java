package com.utad.inso.diso.proyectoFinal.characters.weapons.GeneralWeapon;

import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Fist extends PlayerWeapons{

	public Fist(float dmg, int hitRate, WeaponType weapontype) {
		super(dmg, hitRate, weapontype);
	}
	
	public String WeaponString(){
		return super.WeaponString()+" los puños"+"\n";
	}
	public String WeaponGetName(){
		return "Puño "+weapontype.whatType() +"\n";
	}
}
