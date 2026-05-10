package com.utad.inso.diso.proyectoFinal.world.concreteWorld;

import com.utad.inso.diso.proyectoFinal.world.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.concreteAbstractFactory.*;

public class Muspelheim extends World{

	public Muspelheim(String name, AbstractFactoryEnemies factory) {
		super("Muspelheim", new AF_MuspelheimEnemies());
	}

}
