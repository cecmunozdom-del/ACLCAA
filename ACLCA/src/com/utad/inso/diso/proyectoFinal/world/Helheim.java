package com.utad.inso.diso.proyectoFinal.world;

import com.utad.inso.diso.proyectoFinal.world.abstractFactory.*;
import com.utad.inso.diso.proyectoFinal.world.abstractFactory.concreteFactory.*;

public class Helheim extends World{

	public Helheim(String name, AbstractFactoryEnemy factory) {
		super("Helheim", new AFHelheimEnemy());
	}

}
