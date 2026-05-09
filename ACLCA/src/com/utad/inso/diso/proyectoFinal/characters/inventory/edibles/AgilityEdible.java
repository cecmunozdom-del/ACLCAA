package com.utad.inso.diso.proyectoFinal.characters.inventory.edibles;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class AgilityEdible extends Edibles {
	
	public static final int EFFECT = 5;
	public static final String DESCRIPTION = TYPE + "agilidad +" + EFFECT;
	
	public AgilityEdible(Player player) {
		super(player);
		this.isPermanent = false;
		// TODO Auto-generated constructor stub
	}

	public float getAgility() {
		return player.getAgility() + EFFECT;
	}


}
