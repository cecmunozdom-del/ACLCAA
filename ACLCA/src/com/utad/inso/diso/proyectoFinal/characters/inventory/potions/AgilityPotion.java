package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class AgilityPotion extends Potion {
	

	public AgilityPotion(Player player, String description) {
		super(player, description);
		// TODO Auto-generated constructor stub
	}

	public float getAgility() {
		return player.getAgility() +5;
	}

}
