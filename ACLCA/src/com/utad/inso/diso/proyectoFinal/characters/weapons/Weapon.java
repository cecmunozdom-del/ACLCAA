package com.utad.inso.diso.proyectoFinal.characters.weapons;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.CharacterState;

public abstract class Weapon {
	
	protected float dmg;
	protected int hitRate;
	protected WeaponType weapontype;
	
	public Weapon(float dmg, int hitRate, WeaponType weapontype){
		this.dmg = dmg;
		this.hitRate = hitRate;
		this.weapontype = weapontype;
	}
	public void attack(Character you, Character other) {
	
		//if(random.nextInt(100) < dodgeChance) {
			//takeDmg(actualDmg)
	}
	
	public String WeaponString() {
		return " con "; //Poner el principio en Armas para que quede cómo "X ha atacado a Y con ARMA" 
	}
	
	//public void weaponApplyState(Character other, CharacterState weaponApplyState) {}

	public int getHitRate() {
		return this.hitRate;
	}
}
