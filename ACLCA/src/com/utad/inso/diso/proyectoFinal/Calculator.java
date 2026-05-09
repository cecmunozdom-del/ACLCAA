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
			System.out.println("QuickSoup is null");
			instance = new Calculator();
		}
		else 
			System.out.println("QuickSoup exists");
		

		return instance;
	}
	
	public static void calculateDmg (Character you, Character other) {
		float dmg = you.getDmg();
		float def = other.getDef();
		
		float actualDmg = dmg/def;
	}
	
	public static AttackAction chooseAttack(AttackAction attacks, int numDecorators) {
		Random random = new Random();
	}
}
