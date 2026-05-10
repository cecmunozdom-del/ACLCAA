package com.utad.inso.diso.proyectoFinal.world.concreteWorld;

import com.utad.inso.diso.proyectoFinal.world.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.concreteAbstractFactory.*;

public class Vanaheim extends World{

	public Vanaheim(String name, AbstractFactoryEnemies factory) {
		super("Vanaheim", new AF_VanaheimEnemies());
	}

}
