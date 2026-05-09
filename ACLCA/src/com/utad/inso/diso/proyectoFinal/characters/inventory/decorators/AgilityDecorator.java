package com.utad.inso.diso.proyectoFinal.characters.inventory.decorators;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class AgilityDecorator extends PlayerDecorator {

	public static final String TYPE = "Consumible -> ";
	public static final int EFFECT = 5;
	public static final String DESCRIPTION = TYPE + "agilidad +" + EFFECT;
	
	public AgilityDecorator(Player player) {
		super(player);
		this.effectTurnsDuration = 2;
		this.isPermanent = false;
		// TODO Auto-generated constructor stub
	}

	@Override
    public float getAgility() {
        return player.getAgility() + EFFECT;
    }
	
}
