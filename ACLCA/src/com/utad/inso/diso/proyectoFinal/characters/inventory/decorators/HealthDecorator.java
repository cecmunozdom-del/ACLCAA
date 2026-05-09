package com.utad.inso.diso.proyectoFinal.characters.inventory.decorators;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class HealthDecorator extends PlayerDecorator {
	
	public static final String TYPE = "Consumible -> ";
	public static final int EFFECT = 10;
	public static final String DESCRIPTION = TYPE + "HP +" + EFFECT;

	public HealthDecorator(Player player) {
		super(player);
		this.isPermanent = true;
		// TODO Auto-generated constructor stub
	}
	
	@Override
    public float getCurrentHP() {
        return player.getCurrentHP() + EFFECT;
    }

}
