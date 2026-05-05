package com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.CharacterState;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public class Claw extends Weapon{

	public Claw(float dmg, int hitRate) {
		super(dmg, hitRate);
	}
	
	public String WeaponString(){
		return super.toString()+" las garras";
	}
	public void weaponApplyState(Character other, CharacterState weaponApplyState) {
		other.setState(weaponApplyState);
	}

}
