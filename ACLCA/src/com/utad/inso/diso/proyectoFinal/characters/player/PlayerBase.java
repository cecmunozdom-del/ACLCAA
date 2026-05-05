package com.utad.inso.diso.proyectoFinal.characters.player;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public class PlayerBase extends Player {

	//protected Level level; TODO: parafernalia de los niveles (state)
	protected Action action;
	protected Inventory inventory;
	
	public PlayerBase(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon);
		// TODO Auto-generated constructor stub
	}
	
	public Player tickDecorator() {
		return this; //se devuelve él mismo (base)
	}
	
	public void playerTurn() {
		
		//LÓGICA DE TURNO PLAYER:
		
		//menu();
		
		this.action = new AttackBase();
		
		//action.execute(this, other);
		
		//si elige opción ITEM:
		inventory.showInventory();
		
		//se "resta el turno" (efectos de las pociones)
		//if(other.instanceof(Player)) other.tickDecorator(); TODO: corregir esto porque necesitaría que fuera player
		
		
	}
	
}
