package com.utad.inso.diso.proyectoFinal.characters.weapons.GeneralWeapon;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.CharacterState;
import com.utad.inso.diso.proyectoFinal.characters.weapons.PlayerWeapons;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public class Bow extends PlayerWeapons{

	public Bow(float dmg, int hitRate) {
		super(dmg, hitRate);
	}
	
	public String WeaponString(){
		return super.toString()+" una flecha ";
	}
	public void weaponApplyState(Character other, CharacterState weaponApplyState) {
		other.setState(weaponApplyState);
	}

}
