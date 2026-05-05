package com.utad.inso.diso.proyectoFinal.characters.weapons.GeneralWeapon;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.CharacterState;
import com.utad.inso.diso.proyectoFinal.characters.weapons.PlayerWeapons;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public class Dagger extends PlayerWeapons{

	public Dagger(float dmg, int hitRate) {
		super(dmg, hitRate);
	}
	
	public String WeaponString(){
		return super.toString()+" una daga ";
	}
	public void weaponApplyState(Character other, CharacterState weaponApplyState) {
		other.setState(weaponApplyState);
	}

}
