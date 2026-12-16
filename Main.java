public class Main {

    public static void main(String[] args) {

        Game game = new Game();

        game.registerPlayers();
        game.revealBalances();
        game.collectBet();

    }

}