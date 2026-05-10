package com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.CharacterState;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class PowerOfNature extends Weapon{

	public PowerOfNature(float dmg, int hitRate, WeaponType weapontype) {
		super(dmg, hitRate, weapontype);
	}
	
	public String WeaponString(){
		return super.toString()+" una enredadera "+"\n";
	}
	public void weaponApplyState(Character other, CharacterState weaponApplyState) {
		other.getState().handle(weaponApplyState, other);
	}
	public String WeaponGetName(){
		return "Poder de la naturaleza";
	}
}
