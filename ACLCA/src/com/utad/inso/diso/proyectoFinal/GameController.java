package com.utad.inso.diso.proyectoFinal;

import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;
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
			((Player) player).playerTurn();
			
			//turno de enemigo
			//enemy.turnEnemy();
		}
		
	}

}
