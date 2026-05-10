package com.utad.inso.diso.proyectoFinal.world;

import com.utad.inso.diso.proyectoFinal.world.abstractFactory.*;
import com.utad.inso.diso.proyectoFinal.world.abstractFactory.concreteFactory.*;

public class Alfheim extends World{

	public Alfheim(String name, AbstractFactoryEnemy factory) {
		super("Alfheim", new AFAlfheimEnemy());
	}

}
