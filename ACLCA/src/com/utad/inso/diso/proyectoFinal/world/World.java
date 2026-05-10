package com.utad.inso.diso.proyectoFinal.world;

import java.util.ArrayList;

import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.world.abstractFactory.*;

public class World {
	
	//Atributos
	private String name;
	private AbstractFactoryEnemy factory;
	private ArrayList<BaseEnemy> enemyList;
	
	//Constructores
	public World(String name, AbstractFactoryEnemy factory, ArrayList<BaseEnemy> listaEnemigos) {
		this.name = name;
		this.factory = factory;
		this.enemyList = listaEnemigos;
	}
	
	public World(String name, AbstractFactoryEnemy factory) {
		this.name = name;
		this.factory = factory;
		this.enemyList = factory.createWorldEnemyList();
	}
	
	public ArrayList<BaseEnemy> getEnemyList(){
		return this.enemyList;
	}

}
