package com.utad.inso.diso.proyectoFinal.characters.characterStates;
import com.utad.inso.diso.proyectoFinal.*;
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
			for(int i=0;i<3;i++) {
				System.out.println("\n.\n");
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			System.out.println("\nHas sido aniquilado\n");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			GameController controller = GameController.getInstance();
			System.out.println("\nHas conseguido una puntuación de:"+controller.getPoints()+"\n");
			System.exit(1); //Termina el programa de forma controlada
		}
	}
	@Override
	public String StateDescription() {
		return "está muerto";
	}
}
