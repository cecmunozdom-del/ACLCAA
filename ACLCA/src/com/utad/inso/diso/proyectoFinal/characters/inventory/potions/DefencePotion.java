package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class DefencePotion extends Potion {

	public static final int EFFECT = 5;
	public static final String DESCRIPTION = TYPE + ": defence +" + EFFECT;
	
	public DefencePotion(Player player) {
		super(player);
		this.isPermanent = false;
		// TODO Auto-generated constructor stub
	}

	@Override
    public float getDef() {
        return player.getDef() + EFFECT;
    }
}
