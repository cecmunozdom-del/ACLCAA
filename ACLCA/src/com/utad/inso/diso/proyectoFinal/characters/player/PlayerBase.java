package com.utad.inso.diso.proyectoFinal.characters.player;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.player.playerActionMenu.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class PlayerBase extends Player {

	protected Inventory inventory;
	protected PlayerActionMenu menu;
	protected PlayerAction action;
	
	public PlayerBase(String name, int maxHp, float dmg, float def, float agility, int dodgeChance,
			Weapon weapon, AttackAction attackAction) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, attackAction);

		this.inventory = new Inventory();
		this.menu = new PlayerActionMenu();
		this.action = attackAction; //la acción por defecto es atacar
		// TODO Auto-generated constructor stub
	}
	
	public void playerTurn(Enemy enemy) {
		this.getMenu().playerLogic(this);
		this.action.execute(this, enemy); //con esto le pasamos el player sin sus decorators
	}

	
	public Player tickDecorator() {
		return this; //se devuelve él mismo (base)
	}


	public Edible useEdible() {
		Edible edibleSelected = inventory.chooseEdible();
		return edibleSelected;
	}
	
	public void changeWeapon() {
		
		Weapon actualWeapon = this.getWeapon();
		if(inventory.getWeapons().isEmpty()) {
			System.out.println("No tienes armas");
			return;
		}
			
		PlayerWeapons newWeapon = inventory.choosePlayerWeapon();
		
		this.setWeapon(newWeapon); 
		if(actualWeapon != null) inventory.addWeapon(actualWeapon); //se añade al arraylist el arma nueva
		
	}
	
	//GETTERS Y SETTERS
	public Inventory getInventory() {
		return this.inventory;
	}
	
	@Override
	public PlayerActionMenu getMenu() {
		// TODO Auto-generated method stub
		return this.menu;
	}

	@Override
	public PlayerAction getPlayerAction() {
		return this.action;
	}
	
	@Override
	public void setPlayerAction(PlayerAction action) {
		this.action = action;
		
	}

	@Override
	public Player removeDecoration(int pos) {
		return this;
	}

	@Override
	public int findPos() {
		return 1;
	}

	@Override
	public Player findDecorator(int pos) {
		// TODO Auto-generated method stub
		return this;
	}


	@Override
	public void showStats() {
		System.out.println("\n\t\t Estadísticas de "+ name);
		System.out.println("\t -Vida actual: " + currentHp);
		System.out.println("\t -Daño: " + dmg);
		System.out.println("\t -Defensa " + def);
		System.out.println("\t -Agilidad: " + agility);
		System.out.println("\t -Posibiliad de esquive: " + dodgeChance);
		System.out.println("\t -Arma: " + weapon.WeaponGetName());
	}
	
}
