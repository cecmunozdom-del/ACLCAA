package com.utad.inso.diso.proyectoFinal.characters.player;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.enemies.Enemy;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.player.playerActionMenu.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public abstract class Player extends Character {
	
	public Player(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, 
			Weapon weapon, AttackAction attackAction) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, attackAction);
	}
	
	public void playerTurn(BaseEnemy enemy) {
		this.showStats();
		this.getMenu().playerLogic(this);
		//se le pasa el player con los decorators que tenga desde el que se llame este
		Enemy target = this.getMenu().chooseAffectedBP(this, enemy);
		this.getPlayerAction().execute(this, target);
	}
	
	public void showStats() {
		System.out.println("\n\t\t Estadísticas de "+ getName());
		System.out.println("\t -Vida actual: " + getCurrentHP());
		System.out.println("\t -Daño: " + getDmg());
		System.out.println("\t -Defensa " + getDef());
		System.out.println("\t -Agilidad: " + getAgility());
		System.out.println("\t -Posibiliad de esquive: " + getDodgeChance());
		System.out.println("\t -Arma: " + weapon.WeaponGetName());
	}
	
	//metodos en los que los decorators se llaman hasta llegar a la base
	public abstract Inventory getInventory();
	public abstract void changeWeapon();
	public abstract PlayerAction getPlayerAction();
	public abstract void setPlayerAction(PlayerAction action);
	public abstract PlayerActionMenu getMenu();
	//metodos en los que los decorators hacen su propia cosa
	public abstract Player tickDecorator(); //método para quitar los decorators de player cada x turno

	// Quitar Decoratos

    public abstract Player removeDecoration(int pos);
    public abstract int findPos();
    public abstract Player findDecorator(int pos);
    public void setPlayer(Player player) {
    	
    }
    


}
