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
		Random random = new Random();
		
		if(random.nextInt(100) > hitRate) {
			//TODO obseervable???
			System.out.println(you.getName() + " ha fallado el ataque...");
			return;
		}

		if (random.nextInt(100) < other.getDodgeChance()) {
			System.out.println("¡¡¡" + other.getName() + " ha esquivado el ataque!!!");
			return;	
		}
		other.takeDmg(dmg / other.getDef());
		//if(random.nextInt(100) < dodgeChance) {
			//takeDmg(actualDmg)
	}
	
	public String WeaponString() {
		return " con "; //Poner el principio en Armas para que quede cómo "X ha atacado a Y con ARMA" 
	}
	
	//public void weaponApplyState(Character other, CharacterState weaponApplyState) {}

}
