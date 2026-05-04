package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.player.*;


public abstract class Potion extends PlayerDecorator {
		
	public static final String TYPE = "Using potion";
	
	public Potion(Player player) {
		super(player); //TODO: corregir esta wea
		this.isPermanent = false;
		// TODO Auto-generated constructor stub
	}

}
