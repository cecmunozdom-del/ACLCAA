package com.utad.inso.diso.proyectoFinal.world.concreteWorld;

import com.utad.inso.diso.proyectoFinal.world.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.concreteAbstractFactory.*;

public class Nilfheim extends World{

	public Nilfheim(String name, AbstractFactoryEnemies factory) {
		super("Nilfheim", new AF_NilfheimEnemies());
	}

}
