package com.utad.inso.diso.proyectoFinal.world.abstractFactory;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.enemies.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;

public interface AbstractFactoryEnemy {
	
	//Métodos
	public ArrayList<BaseEnemy> createWorldEnemyList();
}
