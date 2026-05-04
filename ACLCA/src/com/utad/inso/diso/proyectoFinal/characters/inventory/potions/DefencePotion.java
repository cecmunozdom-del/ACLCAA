package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.player.*;


public class DefencePotion extends Potion {

	public DefencePotion(Player player, String description) {
		super(player, description);
		// TODO Auto-generated constructor stub
	}

	@Override
    public float getDef() {
        return player.getDef() + 5;
    }
}
