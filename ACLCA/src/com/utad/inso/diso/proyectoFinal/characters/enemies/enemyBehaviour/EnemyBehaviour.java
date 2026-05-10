package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyBehaviour;

import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public interface EnemyBehaviour {
	public void handle(BaseEnemy base);
	public void setCombatActions(BaseEnemy base);

}
