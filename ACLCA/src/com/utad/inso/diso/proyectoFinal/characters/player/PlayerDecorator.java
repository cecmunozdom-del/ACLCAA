package com.utad.inso.diso.proyectoFinal.characters.player;

import java.util.*;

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
	
	

	@Override
	public Player removeDecoration(int pos) {
		// TODO Auto-generated method stub
		if(pos == findPos())
			return player;
		
		player = player.removeDecoration(pos);
		return this;
		// Player prevDec = findDecorator(pos-1);
		// Player nextDec = findDecorator(pos+1);
		// nextDec.setPlayer(prevDec);
	}


	public void setPlayer(Player player) {
		this.player = player;
	}
	@Override
	public int findPos() {
		// TODO Auto-generated method stub
		return this.player.findPos() +1;
	}


	@Override
	public Player findDecorator(int pos) {
		// TODO Auto-generated method stub
		

		if(this.findPos() == pos) return this;
		return this.player.findDecorator(pos);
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

	public void setCurrentHP(float hp) {
		player.setCurrentHP(hp);
	}
	
	public float getCurrentHP(float hp) {
		return player.getCurrentHP();
	}
    
}
