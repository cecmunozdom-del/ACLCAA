package com.utad.inso.diso.proyectoFinal.world;

import java.util.ArrayList;

import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.world.abstractFactory.*;

public class World {
	
	//Atributos
	String name;
	AbstractFactoryEnemy factory;
	ArrayList<Enemy> listaEnemigos;
	
	//Constructores
	public World(String name, AbstractFactoryEnemy factory, ArrayList<Enemy> listaEnemigos) {
		this.name = name;
		this.factory = factory;
		this.listaEnemigos = listaEnemigos;
	}

}
