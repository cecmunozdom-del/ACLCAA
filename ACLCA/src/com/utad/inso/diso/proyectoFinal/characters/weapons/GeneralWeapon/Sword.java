package com.utad.inso.diso.proyectoFinal.characters.weapons.GeneralWeapon;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.CharacterState;
import com.utad.inso.diso.proyectoFinal.characters.weapons.PlayerWeapons;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;
import com.utad.inso.diso.proyectoFinal.characters.weapons.WeaponType;

public class Sword extends PlayerWeapons{

	private WeaponType weapontype;
	
	public Sword(float dmg, int hitRate, WeaponType weapontype) {
		super(dmg, hitRate, weapontype);
	}
	
	public String WeaponString(){
		return super.toString()+" una afilada espada " + weapontype.whatType();
	}
	
	public void weaponApplyState(Character other, CharacterState weaponApplyState) {
		other.setState(weaponApplyState);
	}
	
	public void weaponType(Character other, CharacterState weaponApplyState) {
		
	}
}
