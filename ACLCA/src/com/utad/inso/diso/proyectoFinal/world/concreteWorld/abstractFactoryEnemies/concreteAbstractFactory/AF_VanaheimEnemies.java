package com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.concreteAbstractFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Frozen.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Normal.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Poison.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.enemyFactory.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.*;

public class AF_VanaheimEnemies extends AbstractFactoryEnemies{
	
	private final int TAM = 5;
	
	@Override
	public ArrayList<BaseEnemy> createWorldEnemyList() {
		Random rand = new Random();
		ArrayList<BaseEnemy> enemyList = new ArrayList<BaseEnemy>();
		for(int i = 0; i < TAM; i++) {
			BaseEnemy baseEnemy;
			if(i == TAM - 1) {
				this.factory = new LeshyFactory();
				baseEnemy = factory.createEnemy(WeaponType.POISON);
				baseEnemy.setAttackAction(new IceAge(baseEnemy.getAttackAction(), 0f, 0f, 0f));
				baseEnemy.setAttackAction(new IceMist(baseEnemy.getAttackAction(), 0f, 0f, 0f));
				baseEnemy.setAttackAction(new IceStorm(baseEnemy.getAttackAction(), 0f, 0f, 0f));
				baseEnemy.setEnemyAction(baseEnemy.getAttackAction());
				enemyList.add(baseEnemy);
			}else {
				int numRandom = rand.nextInt(8);
				if(numRandom >= 0 && numRandom <=3) {
					this.factory = new WitchFactory();
					baseEnemy = factory.createEnemy(WeaponType.POISON);
					baseEnemy.setAttackAction(new GasSecrete(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setAttackAction(new JormungandrDecay(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setAttackAction(new PoisonMist(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setEnemyAction(baseEnemy.getAttackAction());
					enemyList.add(baseEnemy);
				}
				if(numRandom >= 4 && numRandom <=6) {
					this.factory = new TrollFactory();
					baseEnemy = factory.createEnemy(WeaponType.POISON);
					baseEnemy.setAttackAction(new SigurdStone(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setAttackAction(new GasSecrete(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setAttackAction(new JormungandrDecay(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setEnemyAction(baseEnemy.getAttackAction());
					enemyList.add(baseEnemy);
				}
				if(numRandom == 7) {
					this.factory = new DraugrFactory();
					baseEnemy = factory.createEnemy(WeaponType.POISON);
					baseEnemy.setAttackAction(new BeastSlash(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setAttackAction(new PoisonMist(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setAttackAction(new JormungandrDecay(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setEnemyAction(baseEnemy.getAttackAction());
					enemyList.add(baseEnemy);
				}
			}
		}
		return enemyList;
	}

}
