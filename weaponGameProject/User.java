package weaponGame;

public class User {
	public static void main(String[] args) {
		Game g=new Game();
		Weapon w=g.selectWeapon();//new Knife(), new Gun(), new Bomb()
		System.out.println("======");
		w.use();
		
		
	}

}
