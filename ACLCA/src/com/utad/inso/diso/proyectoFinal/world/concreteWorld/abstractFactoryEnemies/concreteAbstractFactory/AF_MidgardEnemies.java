package com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.concreteAbstractFactory;



import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Bleeding.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Normal.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.enemyFactory.*;
import com.utad.inso.diso.proyectoFinal.enemyFactory.concreteEnemyFactory.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.*;

public class AF_MidgardEnemies extends AbstractFactoryEnemies{
	
	private final int TAM = 5;

	@Override
	public ArrayList<BaseEnemy> createWorldEnemyList() {
		Random rand = new Random();
		ArrayList<BaseEnemy> enemyList = new ArrayList<BaseEnemy>();
		for(int i = 0; i < TAM; i++) {
			BaseEnemy baseEnemy;
			if(i == TAM - 1) {
				this.factory = new TrollFactory();
				baseEnemy = factory.createEnemy(WeaponType.NORMAL);
				baseEnemy.setAttackAction(new SigurdStone(baseEnemy.getAttackAction()));
				baseEnemy.setAttackAction(new CorpsePiler(baseEnemy.getAttackAction()));
				baseEnemy.setAttackAction(new LokiCalvary(baseEnemy.getAttackAction()));
				baseEnemy.setEnemyAction(baseEnemy.getAttackAction());
				enemyList.add(baseEnemy);
			}else {
				int numRandom = rand.nextInt(3);
				if(numRandom == 0 || numRandom == 1) {
					this.factory = new WolfFactory();
					baseEnemy = factory.createEnemy(WeaponType.NORMAL);
					baseEnemy.setAttackAction(new FenrirRoar(baseEnemy.getAttackAction()));
					baseEnemy.setAttackAction(new BeastSlash(baseEnemy.getAttackAction()));
					baseEnemy.setAttackAction(new BloodBoon(baseEnemy.getAttackAction()));
					baseEnemy.setEnemyAction(baseEnemy.getAttackAction());
					enemyList.add(baseEnemy);
				}else {
					this.factory = new DraugrFactory();
					baseEnemy = factory.createEnemy(WeaponType.NORMAL);
					baseEnemy.setAttackAction(new BloodBoon(baseEnemy.getAttackAction()));
					baseEnemy.setAttackAction(new BeastSlash(baseEnemy.getAttackAction()));
					baseEnemy.setAttackAction(new LokiCalvary(baseEnemy.getAttackAction()));
					baseEnemy.setEnemyAction(baseEnemy.getAttackAction());
					enemyList.add(baseEnemy);
				}
			}
		}
		return enemyList;
	}

}
