package weaponGame;

import java.util.Scanner;

public class Game {
	
	Game(){
		System.out.println("======Game Has Started====");
	}
	
	
	public   Weapon   selectWeapon() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Score: ");
		int score=sc.nextInt();
		if(score<=400) {
			System.out.println("You Got Knife....");
			Knife k=new Knife();
			return k;
		}else if(score<=800) {
			System.out.println("Press 1 for Knife and 2 for Gun");
			int choice=sc.nextInt();
			if(choice==1) {
				System.out.println("You Got Knife....");
				Knife k=new Knife();
				return k;
			}
			else {
				System.out.println("You got Gun...");
				return new Gun();
			}
		}
		else {
			System.out.println("Press 1 for Knife and 2 for Gun 3 for Bomb");
			int choice=sc.nextInt();
			if(choice==1) {
				System.out.println("You Got Knife....");
				Knife k=new Knife();
				return k;
			}
			else if(choice==2){
				System.out.println("You got Gun...");
				return new Gun();
			}
			else {
				System.out.println("You got Bomb...");
				return new Bomb();
			}
		}
	}

}
