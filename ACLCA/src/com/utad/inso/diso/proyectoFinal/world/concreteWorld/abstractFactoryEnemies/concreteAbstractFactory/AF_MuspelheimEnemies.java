package com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.concreteAbstractFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Fire.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Normal.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.enemyFactory.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.*;

public class AF_MuspelheimEnemies extends AbstractFactoryEnemies{

	private final int TAM = 5;

	@Override
	public ArrayList<BaseEnemy> createWorldEnemyList() {
		Random rand = new Random();
		ArrayList<BaseEnemy> enemyList = new ArrayList<BaseEnemy>();
		for(int i = 0; i < TAM; i++) {
			BaseEnemy baseEnemy;
			if(i == TAM - 1) {
				this.factory = new ElementalFactory();
				baseEnemy = factory.createEnemy(WeaponType.FIRE);
				baseEnemy.setAttackAction(new Combustion(baseEnemy.getAttackAction(), 0f, 0f, 0f));
				baseEnemy.setAttackAction(new FlamesOfHelheim(baseEnemy.getAttackAction(), 0f, 0f, 0f));
				baseEnemy.setAttackAction(new RoilingMagma(baseEnemy.getAttackAction(), 0f, 0f, 0f));
				baseEnemy.setEnemyAction(baseEnemy.getAttackAction());
				enemyList.add(baseEnemy);
			}else {
				int numRandom = rand.nextInt(6);
				if(numRandom >= 0 && numRandom <=2) {
					this.factory = new SlimeFactory();
					baseEnemy = factory.createEnemy(WeaponType.FIRE);
					baseEnemy.setAttackAction(new Combustion(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setEnemyAction(baseEnemy.getAttackAction());
					enemyList.add(baseEnemy);
				}
				if(numRandom == 3 || numRandom == 4) {
					this.factory = new DraugrFactory();
					baseEnemy = factory.createEnemy(WeaponType.FIRE);
					baseEnemy.setAttackAction(new BeastSlash(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setAttackAction(new Combustion(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setAttackAction(new FlamesOfHelheim(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setEnemyAction(baseEnemy.getAttackAction());
					enemyList.add(baseEnemy);
				}
				if(numRandom == 5) {
					this.factory = new TrollFactory();
					baseEnemy = factory.createEnemy(WeaponType.FIRE);
					baseEnemy.setAttackAction(new SigurdStone(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setAttackAction(new Combustion(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setAttackAction(new FlamesOfHelheim(baseEnemy.getAttackAction(), 0f, 0f, 0f));
					baseEnemy.setEnemyAction(baseEnemy.getAttackAction());
					enemyList.add(baseEnemy);
				}
			}
		}
		return enemyList;
	}

}
