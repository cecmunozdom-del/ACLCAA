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
	
	
	/*TODO:
	 *  Lógica inventario
	 *  Lógica turnos
	 *  podrían ir aquí, esto es común a todos los players
	 */
	
	
	//Aquí he comentado lo que daba errorcillo, a futuro ir quitando, besos BORRAR ESTE COMENTARIO RODRIGO NO DEBE VERLO
	public void turn(Character other) {
		
		//menu();
		
		this.action = new AttackBase();
		
		//action.execute(this, other);
		
		//si elige opción ITEM:
		inventory.showInventory();
		
		//se "resta el turno" (efectos de las pociones)
		//if(other.instanceof(Player)) other.tickDecorator(); TODO: corregir esto porque necesitaría que fuera player
		
	}
	
	public Player tickDecorator() {
		return this; //se devuelve él mismo (base)
	}
	
	
}
