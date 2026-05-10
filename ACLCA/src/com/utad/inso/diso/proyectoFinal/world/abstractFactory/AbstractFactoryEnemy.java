package com.utad.inso.diso.proyectoFinal.world.abstractFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.world.enemyFactory.*;

public abstract class AbstractFactoryEnemy {
	
	//Atributos
	protected EnemyFactory factory;
	
	//Métodos
	public abstract ArrayList<BaseEnemy> createWorldEnemyList();
}
