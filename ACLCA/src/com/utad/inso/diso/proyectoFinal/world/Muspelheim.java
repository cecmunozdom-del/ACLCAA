package com.utad.inso.diso.proyectoFinal.world;

import com.utad.inso.diso.proyectoFinal.world.abstractFactory.*;
import com.utad.inso.diso.proyectoFinal.world.abstractFactory.concreteFactory.*;

public class Muspelheim extends World{

	public Muspelheim(String name, AbstractFactoryEnemy factory) {
		super("Muspelheim", new AFMuspelheimEnemy());
	}

}
