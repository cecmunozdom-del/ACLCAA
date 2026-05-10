package com.utad.inso.diso.proyectoFinal;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Bleeding.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Fire.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.GeneralWeapon.*;
import com.utad.inso.diso.proyectoFinal.enemyFactory.*;
import com.utad.inso.diso.proyectoFinal.enemyFactory.concreteEnemyFactory.*;

public class Main {

	public static void main(String[] args) {

		GameController game = GameController.getInstance();
		
		game.startGame();
		
		/*
		AttackAction a = new AttackBase(95, 10);
		//a = new LokiCalvary(a);
		a = new Combustion(a);
		
		Player player = new PlayerBase("Player", 100, 30, 10, 10, 5, new Sword(15, 95, WeaponType.FIRE), a);
		BaseEnemy enemy = new WolfFactory().createEnemy(WeaponType.NORMAL);
		
		player.setPlayerAction(a);
		
		System.out.println(enemy.getCurrentHP());
		
		player.getPlayerAction().execute(player, enemy);
		
		System.out.println(player.getPlayerAction());
		System.out.println(enemy.getCurrentHP());
		
		player.getPlayerAction().execute(player, enemy);
		*/
	}

}
