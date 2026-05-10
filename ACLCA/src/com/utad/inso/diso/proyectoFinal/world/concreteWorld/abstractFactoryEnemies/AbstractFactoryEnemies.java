package com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.enemyFactory.*;

public abstract class AbstractFactoryEnemies {
	
	//Atributos
	protected EnemyFactory factory;
	
	//Métodos
	public abstract ArrayList<BaseEnemy> createWorldEnemyList();
}
