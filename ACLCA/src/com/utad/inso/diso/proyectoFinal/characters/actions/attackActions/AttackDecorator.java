package com.utad.inso.diso.proyectoFinal.characters.actions.attackActions;

public abstract class AttackDecorator extends AttackAction{
	
	protected AttackAction base;
	protected float effectRate;
	
	public AttackDecorator(AttackAction base, float dmg, float hitRate, float effectRate){
		super(hitRate, dmg);
		this.base = base;
		this.hitRate=hitRate;
		this.effectRate=effectRate;
	}
	
	public void printSkill() { base.printSkill();
		System.out.println(this.getPos() + ". " + getClass().getSimpleName());
	}
	
	public void printMenu() {
		System.out.println("----ATAQUES----");
		this.printSkill();
	}
	
	public AttackAction findAttack(int pos) {
		
		if(this.getPos() == pos) return this;
		else return this.base.findAttack(pos);
	
	}
	
	public int getPos() {
		return this.base.getPos()+1;
	}
	
	


}
