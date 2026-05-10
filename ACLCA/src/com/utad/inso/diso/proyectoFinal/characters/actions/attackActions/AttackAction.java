package com.utad.inso.diso.proyectoFinal.characters.actions.attackActions;

import com.utad.inso.diso.proyectoFinal.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public abstract class AttackAction implements PlayerAction, EnemyAction{


	protected float hitRate;
	protected float dmg;
	protected float effectRate;
	
	public AttackAction(float hitRate, float dmg, float effectRate) {
		this.hitRate = hitRate;
		this.dmg = dmg;
		this.effectRate = effectRate;
	}
	
	public void execute(Character you, Character other) {
		Calculator calc = Calculator.getInstance();
		calc.attackLogic(this, you, other);
	}
	
	public abstract void printSkill();
	
	public void printMenu() {
		System.out.println("----ATAQUES----");
		this.printSkill();
	}
	
	//este get posicion tambien nos vale para ver el número de decorators que hay
	public int getPos() {
		return 1;
	}

	public abstract AttackAction findAttack(int pos);
	
	public float getHitRate() {
		return this.hitRate;
	}
	
	public float getDmg() {
		return this.dmg;
	}
	
	public abstract void applyState(Character you, Character other);
		
	
	public float getEffectRate() {
		return this.effectRate;
	}

}
