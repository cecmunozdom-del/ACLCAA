package com.utad.inso.diso.proyectoFinal.characters.character;
import com.utad.inso.diso.proyectoFinal.characters.actions.Action;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public abstract class CharacterDecorator extends Character {
	
	protected Character character;

	public CharacterDecorator(Character character) {
        super(character.getName(),  character.getMaxHp(), character.getDmg(), character.getDef(), character.getAgility(),
            character.getDodgeChance(), character.getWeapon(), character.getAction());
        this.character = character;
    }

	@Override
	public String getName() {
		return this.name;
	}
	
	@Override
	public int getMaxHp() {
		return this.maxHp;
	}
	
	@Override
	public float getDmg() {
		return this.dmg;
	}
	
	@Override
	public float getDef() {
		return this.def;
	}
	
	@Override
	public float getAgility() {
		return this.agility;
	}
	
	@Override
	public int getDodgeChance() {
		return this.dodgeChance;
	}

	@Override
	public Weapon getWeapon() {
		return this.weapon;
	}
	
	@Override
	public Action getAction() {
		return this.action;
	}
	
}
