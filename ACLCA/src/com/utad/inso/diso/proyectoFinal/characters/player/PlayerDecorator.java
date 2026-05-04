package com.utad.inso.diso.proyectoFinal.characters.player;

public abstract class PlayerDecorator extends Player {
	
	protected Player player;

	public PlayerDecorator(Player player) {
        super(player.getName(),  player.getMaxHp(), player.getDmg(), player.getDef(), player.getAgility(),
        		player.getDodgeChance(), player.getWeapon());
        this.player = player;
    }

}
