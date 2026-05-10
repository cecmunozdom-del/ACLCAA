package com.utad.inso.diso.proyectoFinal;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class Calculator {

	private static Calculator instance;
	
	private Calculator() {
		
	}
	
	public static Calculator getInstance() {
		if (instance == null) {
			instance = new Calculator();
		}	

		return instance;
	}
	
	//solo devuelve true si el ataque se ha acertado y el otro no lo ha esquivado
	//Holaaa
	public boolean attackLogic (AttackAction attack, Character you, Character other) {
		Random random = new Random();
			
		float hitChance;
		
		if(attack instanceof AttackBase) hitChance = you.getWeapon().getHitRate();
		else hitChance = attack.getHitRate();
		
		if(random.nextInt(100) >  hitChance) {
			System.out.println(you.getName() + " ha fallado el ataque...");
			return false;
		}else {
			System.out.println(you.getName() + " ha acertado el ataque! Dmg: " +attack.getDmg());
		}
	
		if (random.nextInt(100) < other.getDodgeChance()) {
			System.out.println("¡¡¡" + other.getName() + " ha esquivado el ataque!!!");
			return false;	
		}else {
			System.out.println("¡¡¡" + other.getName() + " no ha podido esquivar el ataque!!!");
			
			if (random.nextInt(100) < attack.getEffectRate()) {
				attack.applyState(you, other);
			}
		}
		
		System.out.println("dmg: " +attack.getDmg() + " def: "+other.getDef()+" actualDmg: "+ attack.getDmg() *(100 - other.getDef()) * 0.01f);
		
		other.takeDmg(attack.getDmg() * (100 - other.getDef()) * 0.01f);
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		return true;
			
	}
	
	public AttackAction chooseAttack(AttackAction attacks) {
		Random random = new Random();
		int randomAttack = random.nextInt(attacks.getPos());
		randomAttack++;
		return attacks.findAttack(randomAttack);		
		
	}
	
	public boolean rngCalculator(int range, int value) {
		Random random = new Random();
		int rng = random.nextInt(range);
		if(rng < value) 	return true;
		else return false;
		
	}
}
