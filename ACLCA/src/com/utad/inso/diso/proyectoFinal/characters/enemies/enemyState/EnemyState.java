package com.utad.inso.diso.proyectoFinal.characters.enemies.enemyState;

import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public interface EnemyState {
	public void handle(BaseEnemy base);
	public void setCombatActions(BaseEnemy base);

}
