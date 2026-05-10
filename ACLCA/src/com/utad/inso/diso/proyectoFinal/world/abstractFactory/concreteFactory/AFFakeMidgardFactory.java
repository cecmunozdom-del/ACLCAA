package com.utad.inso.diso.proyectoFinal.world.abstractFactory.concreteFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.world.abstractFactory.*;
import com.utad.inso.diso.proyectoFinal.world.enemyFactory.*;

public class AFFakeMidgardFactory extends AbstractFactoryEnemy{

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
