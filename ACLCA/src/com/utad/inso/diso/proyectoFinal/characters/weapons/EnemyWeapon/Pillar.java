package com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.CharacterState;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public class Pillar extends Weapon{

	public Pillar(float dmg, int hitRate) {
		super(dmg, hitRate);
	}
	
	public String WeaponString(){
		return super.toString()+" una una afilada espada ";
	}
}
