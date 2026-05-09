package com.utad.inso.diso.proyectoFinal.characters.characterStates;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.player.*;
public class DeadState implements CharacterState{


	//PARA EL PLAYER: LLAMA A GAME OVER, SE ACABA LA PARTIDA Y LA EJECUCION DEL PROGRAMA
	//PARA ENEMY: ES EL DEADSTATE DE UN BODYPART, QUE QUEDA INUTILIZADA
	
	@Override
	public void handle(CharacterState state, Character affected) {
		affected.setState(state);	
		
	}

	@Override
	public void applyState(Character affected) {
		if(affected instanceof Player) {
			System.out.println("\nHas sido aniquilado\n");
			System.exit(1); //Termina el programa de forma controlada
		}
	}
}
