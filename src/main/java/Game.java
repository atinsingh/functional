@FunctionalInterface
public interface Game {
     String playGame(String t1, String t2);
     default void play() {
          System.out.println("Game Started");
     }
}
/*
 ( t1, t2 ) -> { return Math.randor()<0.7?t1, t2};
 */

