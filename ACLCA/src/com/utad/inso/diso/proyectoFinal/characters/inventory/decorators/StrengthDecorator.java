package com.utad.inso.diso.proyectoFinal.characters.inventory.decorators;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class StrengthDecorator extends PlayerDecorator {
	
	public static final String TYPE = "Consumible -> ";
	public static final int EFFECT = 10;
	public static final String DESCRIPTION = TYPE + "fuerza +" + EFFECT;

	public StrengthDecorator(Player player) {
		super(player);
		this.effectTurnsDuration = 3;
		this.isPermanent = false;
		// TODO Auto-generated constructor stub
	}

	
	@Override
    public float getDmg() {
        return player.getDmg() + EFFECT;
    }
	
}
