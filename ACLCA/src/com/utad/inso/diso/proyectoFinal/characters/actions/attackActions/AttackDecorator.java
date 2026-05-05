package com.utad.inso.diso.proyectoFinal.characters.actions.attackActions;

public abstract class AttackDecorator extends AttackAction{
	
	protected AttackAction base;
	protected float dmg;
	
	public AttackDecorator(AttackAction base, float dmg){
		this.base = base;
		this.dmg = dmg;
	}
	
	public abstract void printSkill(int posicion);


}
