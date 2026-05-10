package com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class RootClaws extends Weapon{

	public RootClaws(float dmg, int hitRate, WeaponType weapontype) {
		super(dmg, hitRate, weapontype);
		// TODO Auto-generated constructor stub
	}
	
	public String WeaponString(){
		return super.toString()+" ramas afiladas de arbol"+"\n";
	}
	public void weaponApplyState(Character other, CharacterState weaponApplyState) {
		other.getState().handle(weaponApplyState, other);
	}
	public String WeaponGetName(){
		return "Garras de raíz";
	}
}
