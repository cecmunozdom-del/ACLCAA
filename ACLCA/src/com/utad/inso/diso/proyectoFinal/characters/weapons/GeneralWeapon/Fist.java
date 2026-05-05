package com.utad.inso.diso.proyectoFinal.characters.weapons.GeneralWeapon;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.CharacterState;
import com.utad.inso.diso.proyectoFinal.characters.weapons.PlayerWeapons;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public class Fist extends PlayerWeapons{

	public Fist(float dmg, int hitRate) {
		super(dmg, hitRate);
	}
	
	public String WeaponString(){
		return super.WeaponString()+" los puños";
	}
}
