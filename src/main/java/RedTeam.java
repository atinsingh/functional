public class RedTeam implements Game{
    @Override
    public String playGame(String t1, String t2) {
        return Math.random() < 0.5 ? t1 : t2;
    }
}
