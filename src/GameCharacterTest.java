public class GameCharacterTest {
    static void main(String[] args) {
        GameCharacter c1 = new GameCharacter("Warrior",1,100);
        c1.takeDamage(30);
        c1.heal(10);
        System.out.println(c1.getHealth());
        System.out.println(c1.getLevel());
        System.out.println(c1.getInfo());
        GameCharacter c2 = new GameCharacter("Mage", 3,80);
        //System.out.println(c2.getInfo());
        System.out.println(GameCharacter.getTotalCharacter());
    }
}
