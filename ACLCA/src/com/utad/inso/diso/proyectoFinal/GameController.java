package com.utad.inso.diso.proyectoFinal;

import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Bleeding.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Fire.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.GeneralWeapon.*;
import com.utad.inso.diso.proyectoFinal.world.*;
import com.utad.inso.diso.proyectoFinal.world.abstractFactory.concreteFactory.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;

public class GameController {
	
	//singleton
	private static GameController gameController;
	private Player player;
	private World currentWorld;
	
	private GameController() {
		
	}
	
	public static GameController getInstance() {
		if(gameController == null) gameController = new GameController();
		return gameController;
	}
	
	public void startGame() {
		playerSetUp();
		levelCreation();
		playLevel();
	}
	
	private void playerSetUp(){
		AttackAction a = new AttackBase(95, 10);
		a = new LokiCalvary(a, 20, 95, 95);
		a = new Combustion(a, 30, 90, 90);
		this.player = new PlayerBase("Prueba", 100, 30, 10, 10, 5, new Sword(15, 95, WeaponType.FIRE), a);
	}
	
	private void levelCreation() {
		//TODO: elegir el mundo que se crea ahora (puede depender del nivel)
		this.currentWorld = new World("Midgard", new AFFakeMidgardFactory());
	}
	
	private void playLevel() {
		do {
			//sacamos el proximo enemigo, el primero en la lista
			BaseEnemy nextEnemy = this.currentWorld.getEnemyList().getFirst();
			this.currentWorld.getEnemyList().remove(0);
			
			this.battle(player, nextEnemy);
			
		}while(this.currentWorld.getEnemyList().size() > 0);
	}
	
	//faltan facade, observer
	
	//set up player
	
	//crear primer mundo (midgard)
	
	//empezamos las rondas
	
	
	private void battle(Player player, BaseEnemy enemy) {
		
		//si el enemigo tiene más agilidad, empieza el
		if(enemy.getAgility() > player.getAgility()) {
			enemy.enemyTurn(player);
		}
		
		while(!(player.getState() instanceof DeadState) && !(enemy.getState() instanceof DeadState)) {
			
			//turno de player
			player.playerTurn(enemy);

			//turno de enemigo
			enemy.enemyTurn(player);
			
			//TODO: ENEMY APPLY STATE
			player.getState().applyState(player);
						

		}
		
	}
	
	

}
