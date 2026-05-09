package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyState.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public abstract class BaseEnemy extends Enemy{

	protected ArrayList<BodyPart> essentialBP;
	protected ArrayList<BodyPart> miscBP;
	protected ArrayList<BodyPart> balanceBP;
	protected EnemyState currentAttackState;
	protected String description;
	protected boolean hasBalance;

	
	public BaseEnemy(String name, int maxHp, float dmg, float def, float agility, int dodgeChance,
			Weapon weapon, AttackAction attackAction, EnemyAction enemyAction, CharacterState currentState,
			ArrayList<BodyPart> essentialBP, ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP) 
	{
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, attackAction, currentState, enemyAction);
		this.essentialBP = essentialBP;
		this.miscBP = miscBP;
		this.balanceBP = balanceBP;
		this.currentAttackState = new AgroState();
		this.description = this.getEnemyDescription();
		this.hasBalance = true;
		
	}
	
	@Override
	public void takeDmg(float dmg) {
		super.takeDmg(dmg);
<<<<<<< Updated upstream
=======
<<<<<<< HEAD
=======
>>>>>>> Stashed changes
		//checkStrat();
	}
	
	//todos los métodos aquí dentro son protected para que no se lo puede 
	public void enemyTurn(Character other) {
		removeDeadBodyParts();
		checkEssentialBP(); //esto setteará el torso a muerto si no quedan partes esenciales
		
		//si no está muerto, seguimos adelante con el turno
		if(!(this.currentState instanceof DeadState)) {
			checkBalanceBP();
			enemyLogic();
			bodyPartExecute(other);
		}
	}
	
	//si no tienes partes del cuerpo esenciales, todo el enemigo muere
	protected void checkEssentialBP() {
		if(essentialBP.size() <= 0) {
			this.currentState = new DeadState();
		}
<<<<<<< Updated upstream
		
	}
	
	//si no hay partes del cuerpo que mantengan el balance del enemigo, las partes esenciales se vuelven vulnerables
	protected void checkBalanceBP() {
		if(balanceBP.size() <= 0 && hasBalance) {
			for(BodyPart ebp : essentialBP) {
				ebp.setDodge(5);
			}
			hasBalance = false;
		}
=======
>>>>>>> Stashed changes
		
	}
	
	//si no hay partes del cuerpo que mantengan el balance del enemigo, las partes esenciales se vuelven vulnerables
	protected void checkBalanceBP() {
		if(balanceBP.size() <= 0 && hasBalance) {
			for(BodyPart ebp : essentialBP) {
				ebp.setDodge(5);
			}
			hasBalance = false;
		}
		
>>>>>>> 8a6efd7ec037cb3fb5478018a3f1a3c3728bd382
	}

	//quitamos las partes del cuerpo que estén muertas
	protected void removeDeadBodyParts() {
			
		for(int i=0; i<miscBP.size(); i++) {
			if(miscBP.get(i).getState() instanceof DeadState) {
				miscBP.remove(i);
				i--; //para no saltarnos ninguna parte
			}
			
		}
					
		for(int i=0; i<essentialBP.size(); i++) {
			if(essentialBP.get(i).getState() instanceof DeadState) {
				essentialBP.remove(i);
				i--;
			}
				
		}
			
		for(int i=0; i<balanceBP.size(); i++) {
			if(balanceBP.get(i).getState() instanceof DeadState) {
				balanceBP.remove(i);
				i--; 
			}
			
		}
			
	}
	
	
	protected void enemyLogic() {
		//miramos si está en el state correcto respecto a la vida
		//cambia la variable current state y cambia la acción de las body parts
		currentAttackState.handle(this);
		
	}

	protected void bodyPartExecute(Character other) {
		
		for(BodyPart mbp : miscBP) {
			mbp.getCombatAction().execute(this, other);
		}
		
		for(BodyPart ebp : essentialBP) {
			ebp.getCombatAction().execute(this, other);
		}
		
		for(BodyPart bbp : balanceBP) {
			bbp.getCombatAction().execute(this, other);
		}
		
		
	}
	
	/*
	public void attachEssentialBP(BodyPart bodyPart) {
		this.essentialBP.add(bodyPart);
	}
	
	public void attachMiscBP(BodyPart bodyPart) {
		this.miscBP.add(bodyPart);
	}
	
	public void attachBalanceBP(BodyPart bodyPart) {
		this.balanceBP.add(bodyPart);
	}
	
	
	public void removeEssentialBP(BodyPart bodyPart) {
		this.essentialBP.remove(bodyPart);
	}
	
	public void removeMiscBP(BodyPart bodyPart) {
		this.miscBP.remove(bodyPart);
	}
	public void removeBalanceBP(BodyPart bodyPart) {
		this.balanceBP.remove(bodyPart);
	}*/
	
	public void setAttackState(EnemyState attackState) {
		this.currentAttackState = attackState;
	}
	
	public ArrayList<BodyPart> getEssentialBP(){
		return this.essentialBP;
	}
	
	public ArrayList<BodyPart> getMiscBP(){
		return this.miscBP;
	}
	
	public ArrayList<BodyPart> getBalanceBP(){
		return this.balanceBP;
	}

	public String getEnemyDescription() {
		return "Ante ti se encuentra ";
	}
	public void setEnemyDescription(String description) {
		this.description = description;
	}
}
