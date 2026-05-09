package com.utad.inso.diso.proyectoFinal;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
public class Calculator {

	public static void calculateDmg (Character you, Character other) {
		float dmg = you.getDmg();
		float def = other.getDef();
		
		float actualDmg = dmg/def;
	}
}
