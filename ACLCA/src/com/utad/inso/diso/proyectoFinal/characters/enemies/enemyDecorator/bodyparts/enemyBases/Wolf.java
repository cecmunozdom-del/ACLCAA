package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Wolf extends BaseEnemy{
	
	//Atributos
	private Wolf wolf;
	
	public Wolf(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			AttackAction attackAction, EnemyAction enemyAction, CharacterState currentState,
			ArrayList<BodyPart> essentialBP, ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, attackAction, enemyAction, currentState, essentialBP, miscBP,
				balanceBP);
		// TODO Auto-generated constructor stub
		this.wolf = null;
	}

	
	public String getEnemyDescription() {
		return super.getEnemyDescription() + "un lobo de grandes dimensiones.\n"
				+ "Si no fuera porque has visto a los suyos desmembrar a un humano,\n"
				+ "te pensarías si domesticarlos.\n"
				+ "Un enemigo que ataca en grupo, donde te encuentres\n"
				+ "uno prepárate para que aparezcan más.\n"
				+ "El lobo muestra sus dientes mientras te mira fijamente,\n"
				+ "acercándose lentamente.\n";
	}
	
	public void setEnemyDescription(String description) {
		this.description = description;
	}
}
