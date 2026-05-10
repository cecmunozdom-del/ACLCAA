package com.utad.inso.diso.proyectoFinal.world;

import com.utad.inso.diso.proyectoFinal.world.abstractFactory.*;
import com.utad.inso.diso.proyectoFinal.world.abstractFactory.concreteFactory.*;

public class Vanaheim extends World{

	public Vanaheim(String name, AbstractFactoryEnemy factory) {
		super("Vanaheim", new AFVanaheimEnemy());
	}

}
