package com.utad.inso.diso.proyectoFinal.characters.weapons.GeneralWeapon;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.CharacterState;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Dagger extends PlayerWeapons{

	public Dagger(float dmg, int hitRate, WeaponType weapontype) {
		super(dmg, hitRate, weapontype);
	}
	
	public String WeaponString(){
		return super.toString()+" una daga "+weapontype.whatType() +"\n";
	}
	public void weaponApplyState(Character other, CharacterState weaponApplyState) {
		other.getState().handle(weaponApplyState, other);
	}
	public String WeaponGetName(){
		return "Daga "+weapontype.whatType() +"\n";
	}
}
