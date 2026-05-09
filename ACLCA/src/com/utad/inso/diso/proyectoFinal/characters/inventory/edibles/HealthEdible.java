package com.utad.inso.diso.proyectoFinal.characters.inventory.edibles;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class HealthEdible extends Edibles {
	
	public static final int EFFECT = 15;
	public static final String DESCRIPTION = TYPE + "HP +" + EFFECT;

	public HealthEdible(Player player) {
		super(player);
		this.isPermanent = true;
		// TODO Auto-generated constructor stub
	}

	@Override
	public float getCurrentHP() {
		return player.getCurrentHP() + EFFECT;
	}
	
	
}
