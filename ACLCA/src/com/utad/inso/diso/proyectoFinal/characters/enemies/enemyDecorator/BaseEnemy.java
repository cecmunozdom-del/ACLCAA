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
		
	}
	
	@Override
	public void takeDmg(float dmg) {
		super.takeDmg(dmg);
		checkStrat();
	}
	
	public void checkStrat() {
		
		if(this.getCurrentHP() / this.getMaxHp() < .25f)
			currentAttackState = new DefState();
		
		else if(this.getCurrentHP() / this.getMaxHp() < 0.75f) 
			currentAttackState = new BalanceState();
		
		else
			currentAttackState = new AgroState();
		
	}

	public void enemyLogic() {
		//miramos si está en el state correcto respecto a la vida
		//cambia la variable current state y cambia la acción de las body parts
		currentAttackState.handle(this);
		
	}
	
	//esto es lo que llama el GameController
	public void bodyPartExecute(Character other) {
		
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
	}
	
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
