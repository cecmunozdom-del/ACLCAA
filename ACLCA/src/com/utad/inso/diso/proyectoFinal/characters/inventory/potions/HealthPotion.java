package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class HealthPotion extends Potion {
	
	public static final int EFFECT = 15;
	public static final String DESCRIPTION = TYPE + ": HP +" + EFFECT;

	public HealthPotion(Player player) {
		super(player);
		this.isPermanent = true;
		// TODO Auto-generated constructor stub
	}

	@Override
	public float getCurrentHP() {
		return player.getCurrentHP() + EFFECT;
	}
	
	
}
