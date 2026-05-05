package com.utad.inso.diso.proyectoFinal.world.abstractFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.enemies.*;

public interface AbstractFactoryEnemy {
	
	//Métodos
	public ArrayList<Enemy> createWorldEnemyList();
}
