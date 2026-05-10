package com.utad.inso.diso.proyectoFinal.characters.player;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.player.playerActionMenu.*;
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
	
	public void showStats() {
		this.player.showStats();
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
	
	public void changeWeapon() {
    	this.player.changeWeapon();
    }
	
	
	
	
	//GETTERS Y SETTERS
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
		return player.getState();
	}

    public Inventory getInventory() {
		return this.player.getInventory();
	}
    
    public PlayerActionMenu getMenu() {
    	return this.player.getMenu();
    }
    
    public void setPlayerAction(PlayerAction action) {
    	this.player.setPlayerAction(action);
    }
    
	public PlayerAction getPlayerAction() {
		return this.player.getPlayerAction();
	}
	
	public void setCurrentHP(int hp) {
		this.currentHp = hp;
	}
    
}
