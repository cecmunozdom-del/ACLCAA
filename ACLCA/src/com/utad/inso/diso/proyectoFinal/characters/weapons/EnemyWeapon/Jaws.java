package com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.CharacterState;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public class Jaws extends Weapon{

	public Jaws(float dmg, int hitRate) {
		super(dmg, hitRate);
		// TODO Auto-generated constructor stub
	}
	
	public String WeaponString(){
		return super.WeaponString()+" las mandíbulas";
	}
	public void weaponApplyState(Character other, CharacterState weaponApplyState) {
		setState();
	}
}
