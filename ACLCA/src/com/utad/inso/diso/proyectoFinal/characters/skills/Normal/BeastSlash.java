package com.utad.inso.diso.proyectoFinal.characters.skills.Normal;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class BeastSlash extends Skills{

	public BeastSlash(AttackAction base) {
		super(base, 30, 90, 0);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		//Aqui no es necesario porque no queremos aplicarle este estado, pero por si acaso da error al llamar a esta funcion, la dejamos vacia
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}

//Tier 1
//dmg: 30
//hitRate 90