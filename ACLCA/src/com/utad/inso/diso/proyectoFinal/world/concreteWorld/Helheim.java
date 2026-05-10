package com.utad.inso.diso.proyectoFinal.world.concreteWorld;

import com.utad.inso.diso.proyectoFinal.world.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.concreteAbstractFactory.*;

public class Helheim extends World{

	public Helheim(String name, AbstractFactoryEnemies factory) {
		super("Helheim", new AF_HelheimEnemies());
	}

}
