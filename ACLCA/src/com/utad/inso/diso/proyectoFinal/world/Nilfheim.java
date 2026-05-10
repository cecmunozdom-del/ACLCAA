package com.utad.inso.diso.proyectoFinal.world;

import com.utad.inso.diso.proyectoFinal.world.abstractFactory.*;
import com.utad.inso.diso.proyectoFinal.world.abstractFactory.concreteFactory.*;

public class Nilfheim extends World{

	public Nilfheim(String name, AbstractFactoryEnemy factory) {
		super("Nilfheim", new AFNilfheimEnemy());
	}

}
