package com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon;

import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class SlimeBall extends Weapon {

	public SlimeBall(float dmg, int hitRate, WeaponType weapontype) {
		super(dmg, hitRate, weapontype);
	}
	public String WeaponString(){
		return super.WeaponString()+" una bola de slime"+weapontype.whatType() +"\n";
	}
	public String WeaponGetName(){
		return "Bolas de slime";
	}
}
