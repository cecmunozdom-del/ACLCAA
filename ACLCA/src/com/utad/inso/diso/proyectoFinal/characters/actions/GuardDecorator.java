package com.utad.inso.diso.proyectoFinal.characters.actions;

import com.utad.inso.diso.proyectoFinal.characters.player.*;

public abstract class GuardDecorator extends PlayerDecorator{

	public static final int EFFECT = 30;
	
	public GuardDecorator(Player player) {
		super(player);
		this.isPermanent=false;
		this.effectTurnsDuration=1;
	}
	
	public float getDef() {
		return player.getDef()+EFFECT;
	}

}
