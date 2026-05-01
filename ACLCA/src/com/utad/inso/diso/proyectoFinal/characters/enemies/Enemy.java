package com.utad.inso.diso.proyectoFinal.characters.enemies;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.Character;
import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public abstract class Enemy extends Character{

	protected ArrayList<BodyPart> bodyparts;
	
	public Enemy(String name, int maxHp, float dmg, float def, float agility, Weapon weapon, Action action,
			CharacterState currentState) {
		super(name, maxHp, dmg, def, agility, weapon, action, currentState);
		
	}
	
	public Enemy(String name, int maxHp, float dmg, float def, float agility, Weapon weapon, Action action,
			CharacterState currentState, ArrayList<BodyPart> bodyparts) {
		
		super(name, maxHp, dmg, def, agility, weapon, action, currentState);
		this.bodyparts = bodyparts;
	}

	public void turn() {
		for (BodyPart bodypart : bodyparts) {
			bodypart.executeAction(this);
		}
	}
}
