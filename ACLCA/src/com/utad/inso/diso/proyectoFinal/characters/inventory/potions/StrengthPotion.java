package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class StrengthPotion extends Potion {

	public StrengthPotion(Player player, String description) {
		super(player, description);
		// TODO Auto-generated constructor stub
	}

	@Override
    public float getDmg() {
        return player.getDmg() + 10;
    }

}
