package com.utad.inso.diso.proyectoFinal;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.player.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Normal.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.GeneralWeapon.*;

public class PlayerSetUp {


	//Método para setear todos los parametros del player al iniciar la partida
	public Player playerSetUp(){
		Scanner sc = GameController.getInstance().getScanner();
		//Seteamos las Skills con las que empieza el Player
		AttackAction a = new AttackBase(95, 10);
		a = new BeastSlash(a);
		a = new FenrirRoar(a);
		a = new SigurdStone(a);
		a = new MyriadTruths(a);
		a = new Peck(a);
		
		String name="";
        int hp=0;
        float dmg=0;
        float def=0;
        float agi=0;
        int dodge=0;
        
		while(((hp<=0)||(hp>1000))&&((dodge<=0)||(dodge>100))) {
		System.out.println("Introduca los datos entre 1 y 1000, los recomendados son, en orden, 200, 30, 25, 10, 5");
		//Escaneamos para saber el nombre
		System.out.print("Introduce tu nombre: ");
		
        name = sc.nextLine();
        System.out.print("Introduce tu vida: ");
        hp = sc.nextInt();
        System.out.print("Introduce tu ataque: ");
        dmg = sc.nextFloat();
        System.out.print("Introduce tu defensa: ");
        def = sc.nextFloat();
        System.out.print("Introduce tu agilidad: ");
        agi = sc.nextFloat();
        System.out.print("Introduce tu esquive: ");
        dodge = sc.nextInt();
		}
        
        System.out.println("Elige el arma: ");
        System.out.println("1. Espada\n2. Arco \n3. Daga \n4. Puños");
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
		return new PlayerBase(name, hp, dmg, def, agi, dodge, weapon, a);
	}
}
