package com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.CharacterState;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Wings extends Weapon{

	public Wings(float dmg, int hitRate, WeaponType weapontype) {
		super(dmg, hitRate, weapontype);
	}
	
	public String WeaponString(){
		return super.toString()+" unas poderosas alas capaces de generar verdaderos daños"+"\n";
	}
	public void weaponApplyState(Character other, CharacterState weaponApplyState) {
		other.getState().handle(weaponApplyState, other);
	}
	public String WeaponGetName(){
		return "Alas";
	}
}
