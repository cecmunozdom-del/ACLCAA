package com.utad.inso.diso.proyectoFinal.world.concreteWorld;

import com.utad.inso.diso.proyectoFinal.world.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.concreteAbstractFactory.*;

public class Midgard extends World{

	public Midgard(String name, AbstractFactoryEnemies factory) {
		super("Midgard", new AF_MidgardEnemies());
	}

}
