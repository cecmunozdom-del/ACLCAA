package com.utad.inso.diso.proyectoFinal.characters.actions.attackActions;

public abstract class AttackDecorator extends AttackAction{
	
	protected AttackAction base;
	protected Float dmg;
	
	public AttackDecorator(AttackAction base, Float dmg){
		this.base = base;
		this.dmg = dmg;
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
