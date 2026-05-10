package com.utad.inso.diso.proyectoFinal.characters.weapons;

import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;

public enum WeaponType {

	NORMAL(new NormalState()) ,ICE(new FrozenState()) ,
	FIRE(new BurningState()),POISON(new PoisonState()), 
	ROTTEN(new RottenState()), LIGHT(new BlindState());

	private CharacterState state;
	
	WeaponType(CharacterState state){
		this.state = state;
	}
	
	public String whatType() {
		return("de " + type());
	}
	
	private String type() {
		switch(this) {
			case WeaponType.NORMAL: return "hierro";
			case WeaponType.FIRE: return "fuego";
			case WeaponType.ICE: return "hielo";
			case WeaponType.POISON: return "veneno";
			case WeaponType.ROTTEN: return "putrefacción";
			case WeaponType.LIGHT:	return "luz";
		}
		return " ";
	}
	
	public CharacterState getState() {
		return this.state;
	}
	
}
