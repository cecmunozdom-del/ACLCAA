package com.utad.inso.diso.proyectoFinal.characters.player;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public abstract class PlayerDecorator extends Player {
	
	protected Player player;
	
	public static final int EFFECT = 0; //entero que define el número de efecto (5 de daño, 10 de vida)
	public static final String TYPE = ""; //de esta forma admite otros tipos que no sean consumibles
	public static final String DESCRIPTION = ""; //descripción del buff
	
	protected int effectTurnsDuration = 0;
	protected boolean isPermanent = false;

	public PlayerDecorator(Player player) {
        super(player.getName(),  player.getMaxHp(), player.getDmg(), 
        		player.getDef(), player.getAgility(),
        		player.getDodgeChance(), player.getWeapon(), player.getAttackAction());
        this.player = player;

    }
	
	
	@Override
	public Player tickDecorator() {
		
	    //recursivamente va entrando en cada decoración
	    player = player.tickDecorator();
	
	    if (isPermanent) {
	        return this;
	    }
	
	    //quita un turno, y si no quedan, se elimina el decorator
	    effectTurnsDuration--;
	    
	    if (effectTurnsDuration <= 0) {
	        return player;
	    }
	
	    return this;
	}
	
	@Override
	public PlayerAction playerLogic() {
		return null;
		// TODO Auto-generated method stub
		
	}
	
	
	@Override
    public String getName() {
        return player.getName();
    }

    @Override
    public int getMaxHp() {
        return player.getMaxHp();
    }

    @Override
    public float getDmg() {
        return player.getDmg();
    }

    @Override
    public float getDef() {
        return player.getDef();
    }

    @Override
    public float getAgility() {
        return player.getAgility();
    }

    @Override
    public int getDodgeChance() {
        return player.getDodgeChance();
    }

    @Override
    public Weapon getWeapon() {
        return player.getWeapon();
    }
    
    @Override
    public CharacterState getState() {
		return this.currentState;
	}

    public Inventory getInventory() {
		return this.player.getInventory();
	}
    
    public void changeWeapon() {
    	this.player.changeWeapon();
    }
    
}
