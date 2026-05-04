package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class AgilityPotion extends Potion {
	
	public static final int EFFECT = 5;
	public static final String DESCRIPTION = TYPE + ": agility +" + EFFECT;
	
	public AgilityPotion(Player player) {
		super(player);
		this.isPermanent = false;
		// TODO Auto-generated constructor stub
	}

	public float getAgility() {
		return player.getAgility() + EFFECT;
	}


}
