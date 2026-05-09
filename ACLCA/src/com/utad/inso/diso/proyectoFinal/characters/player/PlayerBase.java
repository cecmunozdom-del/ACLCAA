package com.utad.inso.diso.proyectoFinal.characters.player;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.edibles.*;
import com.utad.inso.diso.proyectoFinal.characters.player.playerActionMenu.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class PlayerBase extends Player {

	//protected Level level; TODO: parafernalia de los niveles (state)
	protected Inventory inventory;
	protected PlayerActionMenu menu;
	
	
	public PlayerBase(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon);
		this.inventory = new Inventory();
		this.menu = new PlayerActionMenu();
		// TODO Auto-generated constructor stub
	}
	
	public Player tickDecorator() {
		return this; //se devuelve él mismo (base)
	}
	


	public void useEdible() {
		Edibles edibleSelected = inventory.chooseEdible();
		
		if(edibleSelected instanceof AgilityEdible) {
			//esto lo tengo que pensar hold it
		}
	}
	
	public void changeWeapon() {
		
		Weapon actualWeapon = this.getWeapon();
		PlayerWeapons newWeapon = inventory.choosePlayerWeapon();
		
		this.setWeapon(newWeapon); 
		if(actualWeapon != null) inventory.addWeapon(actualWeapon); //se añade al arraylist el arma nueva
		
	}
	
	public Inventory getInventory() {
		return this.inventory;
	}

	@Override
	public PlayerAction playerLogic() {
		// TODO Auto-generated method stub
		return menu.playerLogic(this.getInventory());
	}
	
	
}
