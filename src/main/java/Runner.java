public class Runner {
    public static void main(String[] args) {
        Game game  = new RedTeam();
        System.out.println("winner = " + game.playGame("Red", "Blue"));

        Game cricket  = new Game() {
            @Override
            public String playGame(String t1, String t2) {
                return t1;
            }
        };

        System.out.println("winner = " + cricket.playGame("India", "Pakistan"));

        Game game3 =  ( t1, t2 ) -> { return Math.random()<0.7?t1:t2;};
        System.out.println("winner = " + game3.playGame("Canada", "USA"));

        Eat obj = ()->{
            System.out.println("Eating ladoos");
        };

        obj.eat();



    }
}

@FunctionalInterface
interface Eat {
    void eat();
}
