package com.utad.inso.diso.proyectoFinal.characters.inventory.edibles;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class DefenceEdible extends Edibles {

	public static final int EFFECT = 5;
	public static final String DESCRIPTION = TYPE + "defensa +" + EFFECT;
	
	public DefenceEdible(Player player) {
		super(player);
		this.isPermanent = false;
		// TODO Auto-generated constructor stub
	}

	@Override
    public float getDef() {
        return player.getDef() + EFFECT;
    }
}
