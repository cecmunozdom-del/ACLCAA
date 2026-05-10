package com.utad.inso.diso.proyectoFinal.world.abstractFactory.concreteFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.normal.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon.*;
import com.utad.inso.diso.proyectoFinal.world.abstractFactory.*;

public class AFMidgardEnemy implements AbstractFactoryEnemy{
	
	private final int TAM = 5;
	
	//(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
	//CombatAction action, CharacterState currentState, ArrayList<BodyPart> essentialBP,
	//ArrayList<BodyPart> miscBP, ArrayList<BodyPart> balanceBP, String descripction) 

	/*
	@Override
	public ArrayList<BaseEnemy> createWorldEnemyList() {
		Random rand = new Random();
		ArrayList<BaseEnemy> enemyList = new ArrayList<BaseEnemy>();
		for(int i = 0; i < TAM; i++) {
			if(i == TAM - 1) {
				//String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon, Action action,
				//CharacterState currentState
				ArrayList<BodyPart> essentialBP = new ArrayList<BodyPart>();
				essentialBP.add(new Head("Cabeza Troll", 50, 5f, 5f, 2f, 10, (Weapon) new NoWeapon(0f, 0, WeaponType.NORMAL), (Action) null, (CharacterState) new NormalState()));
				//enemyList.add(new Troll("Troll de las montañas", 150, 15f, 15f, 6f, 5f, new NoWeapon(0f, 0, new NormalState()), );
			}
		}
		return enemyList;
	}*/

}
