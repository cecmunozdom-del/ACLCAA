package com.utad.inso.diso.proyectoFinal.characters.inventory.edibles;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class StrengthEdible extends Edibles {
	
	public static final int EFFECT = 10;
	public static final String DESCRIPTION = TYPE + "ataque +" + EFFECT;
	
	public StrengthEdible(Player player) {
		super(player);
		this.isPermanent = false;
		// TODO Auto-generated constructor stub
	}

	@Override
    public float getDmg() {
        return player.getDmg() + EFFECT;
    }

	

}
