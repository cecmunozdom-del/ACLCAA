package com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.concreteAbstractFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.enemyFactory.*;
import com.utad.inso.diso.proyectoFinal.enemyFactory.concreteEnemyFactory.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.*;

public class AF_FakeMidgard extends AbstractFactoryEnemies{

	private EnemyFactory f;
	
	@Override
	public ArrayList<BaseEnemy> createWorldEnemyList() {
		
		ArrayList<BaseEnemy> list = new ArrayList<BaseEnemy>();
		
		//añadir lobo
		f = new WolfFactory();
		list.add(f.createEnemy(WeaponType.NORMAL));
		f = new TrollFactory();
		list.add(f.createEnemy(WeaponType.NORMAL));
		
		
		return list;
	}

	
}
