package com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon;

import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public class SlimeBall extends Weapon {

	public SlimeBall(float dmg, int hitRate) {
		super(dmg, hitRate);
	}
	public String WeaponString(){
		return super.WeaponString()+" una bola de slime";
	}
}
