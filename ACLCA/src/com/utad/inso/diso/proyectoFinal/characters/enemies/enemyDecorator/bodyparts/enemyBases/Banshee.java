package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Banshee extends BaseEnemy{

	
	public Banshee(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			AttackAction attackAction, EnemyAction enemyAction, CharacterState currentState,
			ArrayList<BodyPart> essentialBP, ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, attackAction, enemyAction, currentState, essentialBP, miscBP,
				balanceBP);
		// TODO Auto-generated constructor stub
	}
	public String getEnemyDescription() {
		return super.getEnemyDescription() + "el espírutu de una anciana vestida de luto.\n"
				+ "Su cabellera pelirroja está despeinada por un viento que no parece existir.\n"
				+ "Un enemigo veloz y duradero, pero no muy resistentes.\n"
				+ "Su rostro espantoso parece captar gran parte de tu atención,\n"
				+ "junto a un tenue brillo promeniente de su pecho."
				+ "\nSus manos son decoradas por largas uñas.\n";	
	}
	public void setEnemyDescription(String description) {
		this.description = description;
	}
	
	@Override
	//hacemos este override porque no tiene piernas
	protected void checkBalanceBP() {
		
	}
}
