package com.utad.inso.diso.proyectoFinal.characters.inventory.edibles;

import com.utad.inso.diso.proyectoFinal.characters.player.*;


public abstract class Edibles extends PlayerDecorator {
		
	public static final String TYPE = "Consumible:  ";
	
	public Edibles(Player player) {
		super(player);
		this.isPermanent = false;
		// TODO Auto-generated constructor stub
	}

}
