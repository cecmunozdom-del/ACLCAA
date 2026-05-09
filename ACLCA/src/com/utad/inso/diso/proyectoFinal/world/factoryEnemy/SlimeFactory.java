package com.utad.inso.diso.proyectoFinal.world.factoryEnemy;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.enemyBases.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.normal.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.EnemyWeapon.*;

public class SlimeFactory implements EnemyFactory{

	@Override
	public Weapon createWeapon() {
		return new SlimeBall(5, 100, null);
	}

	@Override
	public ArrayList<BodyPart> createEssentialBP() {
		ArrayList<BodyPart> essentialBP = new ArrayList<BodyPart>();
		essentialBP.add(new Head("Slime", 30, 5f, 5f, 20f, 5, this.createWeapon(), new AttackBase(100f, 5f), new NormalState(), null));
		return essentialBP;
	}

	@Override
	public ArrayList<BodyPart> createMiscBP() {
		ArrayList<BodyPart> miscBP = new ArrayList<BodyPart>();
		return miscBP;
	}

	@Override
	public ArrayList<BodyPart> createBalanceBP() {
		ArrayList<BodyPart> balanceBP = new ArrayList<BodyPart>();
		return balanceBP;
	}

	@Override
	public Enemy createEnemy() {
		return new Slimes("Slime verde", 30, 5f, 5f, 20f, 5, this.createWeapon(), new AttackBase(100f, 5f), null, new NormalState(), this.createEssentialBP(), this.createMiscBP(), this.createBalanceBP());
	}

}
