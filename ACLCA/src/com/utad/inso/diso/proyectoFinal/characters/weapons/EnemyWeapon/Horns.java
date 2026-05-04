package com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon;


import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public class Horns extends Weapon{

	public Horns(float dmg, int hitRate) {
		super(dmg, hitRate);
	}
	
	public String WeaponString(){
		return super.toString()+" una una afilada espada ";
	}
}
