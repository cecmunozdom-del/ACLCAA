package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class HealthPotion extends Potion {

	public HealthPotion(Player player, String description) {
		super(player, description);
		// TODO Auto-generated constructor stub
	}

	@Override
	public float getCurrentHP() {
		return player.getCurrentHP() + 15;
	}
}
