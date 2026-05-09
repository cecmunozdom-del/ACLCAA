package com.utad.inso.diso.proyectoFinal.characters.actions;

import com.utad.inso.diso.proyectoFinal.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;

public class DefenseAction implements EnemyAction{

	@Override
	public void execute(Character you, Character other) {
		// TODO Auto-generated method stub
		Enemy enemy = (Enemy) you;
		enemy.armourUp();
		
	}

}
