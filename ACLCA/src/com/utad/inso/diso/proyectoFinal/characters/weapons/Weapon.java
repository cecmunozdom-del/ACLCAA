package com.utad.inso.diso.proyectoFinal.characters.weapons;

public abstract class Weapon {
	
	protected float dmg;
	protected int hitRate;
	protected WeaponType weapontype;
	
	public Weapon(float dmg, int hitRate, WeaponType weapontype){
		this.dmg = dmg;
		this.hitRate = hitRate;
		this.weapontype = weapontype;
	}
	
	public String WeaponString() {
		return " con "; //Poner el principio en Armas para que quede cómo "X ha atacado a Y con ARMA" 
	}
	
	public WeaponType getWeaponType() {
		return this.weapontype;
	}
	
	//public void weaponApplyState(Character other, CharacterState weaponApplyState) {}

	public int getHitRate() {
		return this.hitRate;
	}
	public String WeaponGetName(){
		return "";
	}
}
