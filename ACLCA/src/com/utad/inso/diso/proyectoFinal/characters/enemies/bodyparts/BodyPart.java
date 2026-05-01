package com.utad.inso.diso.proyectoFinal.characters.enemies.bodyparts;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public abstract class BodyPart extends Enemy{

	public BodyPart(String name, int maxHp, float dmg, float def, float agility, Weapon weapon, Action action,
			CharacterState currentState) {
		super(name, maxHp, dmg, def, agility, weapon, action, currentState);
		// TODO Auto-generated constructor stub
	}

}
