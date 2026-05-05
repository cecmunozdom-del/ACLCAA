package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.player.*;


public abstract class Edible extends PlayerDecorator {
		
	public static final String TYPE = "Consuming edible:  ";
	
	public Edible(Player player) {
		super(player);
		this.isPermanent = false;
		// TODO Auto-generated constructor stub
	}

}
