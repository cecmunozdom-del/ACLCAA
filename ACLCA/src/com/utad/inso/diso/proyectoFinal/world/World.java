package com.utad.inso.diso.proyectoFinal.world;

import java.util.ArrayList;

import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.*;

public abstract class World {
	
	//Atributos
	private String name;
	private AbstractFactoryEnemies factory;
	private ArrayList<BaseEnemy> enemyList;
	
	//Constructores
	public World(String name, AbstractFactoryEnemies factory) {
		this.name = name;
		this.factory = factory;
		this.enemyList = factory.createWorldEnemyList();
	}
	
	public ArrayList<BaseEnemy> getEnemyList(){
		return this.enemyList;
	}

}
