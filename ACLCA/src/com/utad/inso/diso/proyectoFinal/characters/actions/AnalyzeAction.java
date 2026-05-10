package com.utad.inso.diso.proyectoFinal.characters.actions;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;

public class AnalyzeAction implements PlayerAction {

	@Override
	public void execute(Character you, Character other) {
		System.out.println(((BaseEnemy) other).getEnemyDescription());
		
	}

}
