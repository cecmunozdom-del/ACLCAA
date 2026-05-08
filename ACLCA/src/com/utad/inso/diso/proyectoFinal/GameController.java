package com.utad.inso.diso.proyectoFinal;

import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class GameController {
	
	//singleton
	private static GameController gameController;
	
	public static GameController getInstance() {
		if(gameController == null) gameController = new GameController();
		return gameController;
	}
	
	
	//faltan facade, observer
	
	//set up player
	
	//crear primer mundo (midgard)
	
	//empezamos las rondas
	
	
	public void battle(Character player, Character enemy) {
		
		while(!(player.getState() instanceof DeadState) && !(enemy.getState() instanceof DeadState)) {
			
			//turno de player
			Action playerAction = ((Player) player).playerLogic();
			playerAction.execute(player, enemy);

			//turno de enemigo
			Action enemyAction = ((Enemy) enemy).enemyLogic();
			enemyAction.execute(player, enemy);
						

		}
		
	}
	
	

}
