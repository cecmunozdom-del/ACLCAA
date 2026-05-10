package com.utad.inso.diso.proyectoFinal.world;

import com.utad.inso.diso.proyectoFinal.world.abstractFactory.*;
import com.utad.inso.diso.proyectoFinal.world.abstractFactory.concreteFactory.*;

public class Midgard extends World{

	public Midgard(String name, AbstractFactoryEnemy factory) {
		super("Midgard", new AFMidgardEnemy());
	}

}
