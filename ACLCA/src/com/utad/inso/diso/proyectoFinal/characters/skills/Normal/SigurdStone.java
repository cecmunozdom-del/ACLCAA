package com.utad.inso.diso.proyectoFinal.characters.skills.Normal;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class SigurdStone extends Skills{

	public SigurdStone(AttackAction base) {
		super(base, 80, 65, 0);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		//Aqui no es necesario porque no queremos aplicarle este estado, pero por si acaso da error al llamar a esta funcion, la dejamos vacia
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}

//Tier 2
//dmg: 80
//hitRate 65