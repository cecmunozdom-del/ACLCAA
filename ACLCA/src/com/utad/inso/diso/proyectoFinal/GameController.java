package com.utad.inso.diso.proyectoFinal;

import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.inventory.edibles.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Bleeding.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Fire.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Frozen.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Light.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Normal.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Poison.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.GeneralWeapon.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.*;
import com.utad.inso.diso.proyectoFinal.world.*;
import com.utad.inso.diso.proyectoFinal.world.concreteWorld.abstractFactoryEnemies.concreteAbstractFactory.*;

import java.lang.reflect.*;
import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;

public class GameController {
	
	Random random = new Random();
	
	//singleton
	private static GameController gameController;
	private Scanner sc;
	private Player player;
	private World currentWorld;
	private int points;
	
	private GameController() {
		this.sc = new Scanner(System.in); //el ÚNICO scanner de toda la partida
		
	}
	
	public static GameController getInstance() {
		if(gameController == null) gameController = new GameController();
		return gameController;
	}
	
	public void startGame() {
		
		int i=0;
		playerSetUp();
		//Bucle while que lo juega 
		while(i<6) {
			levelCreation(i);
			playLevel(player);
			i++;
		}		
	}
	
	//Método para setear todos los parametros del player al iniciar la partida
	private void playerSetUp(){
		//Seteamos las Skills con las que empieza el Player
		AttackAction a = new AttackBase(95, 10);
		a = new BeastSlash(a);
		a = new FenrirRoar(a);
		a = new SigurdStone(a);
		a = new MyriadTruths(a);
		a = new Peck(a);
		
		System.out.println("Introduca los datos, los recomendados son, en orden, 200, 30, 25, 10, 5");
		//Escaneamos para saber el nombre
		System.out.print("Introduce tu nombre: ");
		
        String name = sc.nextLine();
        System.out.print("Introduce tu vida: ");
        int hp = sc.nextInt();
        System.out.print("Introduce tu ataque: ");
        float dmg = sc.nextFloat();
        System.out.print("Introduce tu defensa: ");
        float def = sc.nextFloat();
        System.out.print("Introduce tu agilidad: ");
        float agi = sc.nextFloat();
        System.out.print("Introduce tu esquive: ");
        int dodge = sc.nextInt();
        
        
        System.out.println("Elige el arma: ");
        System.out.println("1. Espada\n 2.Arco \n 3.Daga \n 4.Puños");
        int opcion = sc.nextInt();
        Weapon weapon;
        switch (opcion) {
        
        	case 1:
        		weapon = new Sword(15, 90, WeaponType.NORMAL);
        		break;
        	case 2:
        		weapon = new Bow(10, 85, WeaponType.NORMAL);
        		break;
        	case 3:
        		weapon = new Dagger(10, 100, WeaponType.NORMAL);
        		break;
        	case 4:
        		weapon = new Fist(2, 100, WeaponType.NORMAL);
        		break;
        	default:
        		weapon = new Sword(15, 90, WeaponType.NORMAL);
        		break;
        }
        
        //Creamos al Player
		this.player = new PlayerBase(name, hp, dmg, def, agi, dodge, weapon, a);
	}
	
	//Metodo que crea el nivel
	private void levelCreation(int number) {
		
		//Con este switch sabemos que mundo tenemos que crear
		switch(number) {
			case 0:
				this.currentWorld = new Midgard("Midgard", new AF_MidgardEnemies());
				break;
			case 1:
				player.setAttackAction(new BloodBoon(player.getAttackAction()));
				player.setAttackAction(new CorpsePiler(player.getAttackAction()));
				player.setAttackAction(new LokiCalvary(player.getAttackAction()));
				this.currentWorld = new Muspelheim("Muspelheim", new AF_MuspelheimEnemies());
				break;
			case 2:
				player.setAttackAction(new Combustion(player.getAttackAction()));
				player.setAttackAction(new RoilingMagma(player.getAttackAction()));
				player.setAttackAction(new FlamesOfHelheim(player.getAttackAction()));
				this.currentWorld = new Nilfheim("Nilfheim", new AF_NilfheimEnemies());
				break;
			case 3:
				player.setAttackAction(new IceMist(player.getAttackAction()));
				player.setAttackAction(new IceStorm(player.getAttackAction()));
				player.setAttackAction(new IceAge(player.getAttackAction()));
				this.currentWorld = new Vanaheim("Vanaheim", new AF_VanaheimEnemies());
				break;
			case 4:
				player.setAttackAction(new PoisonMist(player.getAttackAction()));
				player.setAttackAction(new GasSecrete(player.getAttackAction()));
				player.setAttackAction(new JormungandrDecay(player.getAttackAction()));
				this.currentWorld = new Alfheim("Alfheim", new AF_AlfheimEnemies());
				break;
			case 5:
				player.setAttackAction(new LightBeam(player.getAttackAction()));
				player.setAttackAction(new MimirWell(player.getAttackAction()));
				player.setAttackAction(new ValhallaShine(player.getAttackAction()));
				this.currentWorld = new Helheim("Helheim", new AF_HelheimEnemies());
				break;
			default:
				break;
		}
	}
	
	private void playLevel(Player player) {
		
		//se cura el player
		player.setCurrentHP(player.getMaxHp());
		
		System.out.println("BIENVENIDO AL MUNDO " + currentWorld.getName());
		
		do {
			//sacamos el proximo enemigo, el primero en la lista
			BaseEnemy nextEnemy = this.currentWorld.getEnemyList().getFirst();
			this.currentWorld.getEnemyList().remove(0);
			
			this.battle(player, nextEnemy);
			
		} while(this.currentWorld.getEnemyList().size() > 0);
		
		//termina el mundo
		System.out.println("¡HAS SALIDO DE ESTE MUNDO, CON NUEVAS HABILIDADES!");
	}
	
	private void battle(Player player, BaseEnemy enemy) {
		
		System.out.println("Te enfrentas a "+ enemy.getName());
		
		//si el enemigo tiene más agilidad, empieza el
		if(enemy.getAgility() > player.getAgility()) {
			enemy.enemyTurn(player);
		}
		
		while(!(player.getState() instanceof DeadState) && !(enemy.getState() instanceof DeadState)) {
			
			//turno de player
			if(player instanceof GuardDecorator)
				player = player.removeDecoration(player.findPos());
			player.tickDecorator();
			
			player.playerTurn(enemy);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

			//turno de enemigo
			enemy.enemyTurn(player);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			//Enemy apply state
			enemy.bodyPartApplyState(enemy);
			
			//Player apply state
			player.getState().applyState(player);
		}
		
		//Gestión de muerte de enemigo y loot
		if(enemy.getState() instanceof DeadState) {
			points+=1;
			System.out.println(enemy.getName()+" ha sido derrotado\n");
			System.out.println("Parece que ha soltado algo... Lo recoges.");
			
			int chance = random.nextInt(2);
			
			if(chance == 0) {
				
				ArrayList<Edible> edibles = new ArrayList<>();

				edibles.add(new AgilityEdible());
				edibles.add(new CureAll());
				edibles.add(new DefenseEdible());
				edibles.add(new HealthEdible());
				edibles.add(new StrengthEdible());

				int num = random.nextInt(edibles.size());

				player.getInventory().addEdible(edibles.get(num));
				System.out.println("Se ha añadido un nuevo consumible a tu inventario.");
				
			} else {
				
				ArrayList<PlayerWeapons> weapons = new ArrayList<>();

				weapons.add(new Bow(20, 80, WeaponType.NORMAL));
				weapons.add(new Dagger(20, 80, WeaponType.NORMAL));
				weapons.add(new Fist(20, 80, WeaponType.NORMAL));
				weapons.add(new Sword(20, 80, WeaponType.NORMAL));
				
				int num = random.nextInt(weapons.size());

				player.getInventory().addWeapon(weapons.get(num));
				System.out.println("Se ha añadido un nuevo consumible a tu inventario.");
				
			}
				
		}
	}
	
	public  <T extends PlayerDecorator> void decoratePlayer(Class<T> decorator) {
		try {
			this.player = decorator.getConstructor(Player.class).newInstance(this.player);
			System.out.println(player.getClass());
		} catch (InstantiationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public  <T extends PlayerDecorator> void decoratePlayer(Class<T> decorator) {
		try {
			this.player = decorator.getConstructor(Player.class).newInstance(this.player);
			System.out.println(player.getClass());
		} catch (InstantiationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public int getPoints() {
		return this.points;
	}
	
	public void printEndGame() {
		System.out.println("\t \t FELICIDADES");
		System.out.println("has acabado LAS MARAVILLOSAS AVENTURAS DE ODÍN Y SUS AMIGOS: DECORATORS Y PAQUETES, EL RETORNO DE ROYALBATTLE");
		System.out.println("Tu puntuación final es de "+ points);
	}
	
	public Scanner getScanner() {
		return this.sc;
	}
}
