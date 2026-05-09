package com.utad.inso.diso.proyectoFinal.characters.inventory.decorators;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public class DefenceDecorator extends PlayerDecorator {
	
	public static final String TYPE = "Consumible -> ";
	public static final int EFFECT = 5;
	public static final String DESCRIPTION = TYPE + "defensa  +" + EFFECT;

	public DefenceDecorator(Player player) {
		super(player);
		this.effectTurnsDuration = 3;
		this.isPermanent = false;
		// TODO Auto-generated constructor stub
	}

	@Override
    public float getDef() {
        return player.getDef() + EFFECT;
    }
	
}
