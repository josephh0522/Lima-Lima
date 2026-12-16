
import java.util.Scanner;
import java.util.ArrayList;

public class Game {

    Scanner scanner = new Scanner(System.in);
    ArrayList<Player> players = new ArrayList<>();
    ArrayList<Player> activePlayers = new ArrayList<>();

    int playersPool = 0;
    int pusta = 5;

    public void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void registerPlayers() {
        clearScreen();

        System.out.println("\n");
        System.out.println("LIMA-LIMA");
        System.out.println();

        int numberOfPlayers;

        do {
            System.out.print("Ilan kayo, mga boss? ");
            numberOfPlayers = scanner.nextInt();
            scanner.nextLine();

            if (numberOfPlayers < 2) {
                System.out.println("\nBaliw, dalawa dapat kayo!");
            }

        } while (numberOfPlayers < 2);

        for (int i = 1; i <= numberOfPlayers; i++) {
            System.out.print("\nSino ang sasali #" + i + "? ");
            String name = scanner.nextLine();

            int balance = ((int)(Math.random() * 4) + 3) * 5;

            Player player = new Player(name, balance);
            players.add(player);
        }

        System.out.println("\nAng tagal, na-kumpleto rin.");
        System.out.println("\nTingnan natin kung sino ang susuwertehin!");

        System.out.println("\nPindutin ang ENTER para magpatuloy...");
        scanner.nextLine();
    }

    public void revealBalances() {
        for (Player player : players) {
            clearScreen();

            System.out.println("\n");
            System.out.println("PUHUNAN");
            System.out.println();
            System.out.println("Pera ni " + player.name);
            System.out.println("\nBinibilang na ang puhunan...");
            System.out.println("\nPindutin ang ENTER para makita!");
            scanner.nextLine();

            clearScreen();

            System.out.println("\n");
            System.out.println("PUHUNAN");

            player.displayInfo();

            System.out.println("O ayan! Ingatan ang puhunan mo!");

            System.out.println("\nPindutin ang ENTER para sa susunod na manlalaro...");
            scanner.nextLine();
        }

        clearScreen();

        System.out.println("\n");
        System.out.println("KUMPLETO NA ANG LAHAT");
        System.out.println();
        System.out.println("G na ba mga, Aydol?");

        System.out.println("\nPindutin ang ENTER para magpatuloy...");
        scanner.nextLine();
    }

    public void collectBet() {
        boolean playAgain = true;
        int round = 1;

        while (playAgain) {
            playersPool = 0;
            activePlayers.clear();

            clearScreen();

            System.out.println("\n");
            System.out.println("LIMA-LIMA");
            System.out.println("ROUND " + round);
            System.out.println();

            do {
                System.out.print("Magkano ang bet? PHP ");
                pusta = scanner.nextInt();
                scanner.nextLine();

                if (pusta <= 0 || pusta % 5 != 0) {
                    System.out.println("\nInvalid bet! Dapat multiple of 5.");
                    System.out.println("Halimbawa: 5, 10, 15, 20, 25...");
                }

            } while (pusta <= 0 || pusta % 5 != 0);

            System.out.println("\nPUSTA: PHP " + pusta);

            System.out.println("\nPindutin ang ENTER para magpatuloy...");
            scanner.nextLine();

            for (Player player : players) {
                clearScreen();

                System.out.println("\n");
                System.out.println("ROUND " + round);
                System.out.println("PUSTA");
                System.out.println();
                System.out.println("Manlalaro: " + player.name);
                System.out.println("Puhunan: PHP " + player.balance);
                System.out.println("Bet: PHP " + pusta);

                if (player.balance >= pusta) {
                    player.balance -= pusta;
                    playersPool += pusta;
                    activePlayers.add(player);

                    System.out.println("\nPHP " + pusta + " ang ipinusta mo!");
                    System.out.println("Natitirang Puhunan: PHP " + player.balance);

                } else {
                    System.out.println("\nKulang ang puhunan mo!");
                    System.out.println("Lakas mo naman para sumali pa.");
                }

                System.out.println("\nPindutin ang ENTER para magpatuloy...");
                scanner.nextLine();
            }

            if (activePlayers.size() < 2) {
                for (Player player : activePlayers) {
                    player.balance += pusta;
                }

                playersPool = 0;

                clearScreen();

                System.out.println("\n");
                System.out.println("HINDI MATUTULOY ANG ROUND!");
                System.out.println();
                System.out.println("Wala na kayong pera mga G.");
                System.out.println("Kailangan ng hindi bababa sa dalawang manlalaro.");

                break;
            }

            clearScreen();

            System.out.println("\n");
            System.out.println("LIMA-LIMA");
            System.out.println();
            System.out.println("KABUUANG PUSTA");
            System.out.println();
            System.out.println("PHP " + playersPool);

            System.out.println("\nPindutin ang ENTER para magsimula...");
            scanner.nextLine();

            startShootingRound();

            clearScreen();

            System.out.println("\n");
            System.out.println("LIMA-LIMA");
            System.out.println();
            System.out.println("G pa ba kayo?");
            System.out.println();
            System.out.println("[Y] YES");
            System.out.println("[N] NO");

            System.out.print("\nChoice: ");
            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("Y")) {
                playAgain = true;
                round++;

            } else if (choice.equalsIgnoreCase("N")) {
                playAgain = false;

            } else {
                System.out.println("\nInvalid choice!");
                System.out.println("GGs na mga Aydol.");

                playAgain = false;
            }
        }

        showFinalBalances();
    }

    public void startShootingRound() {
        int shootingRound = 1;

        while (activePlayers.size() > 1) {
            ArrayList<Player> roundPlayers = new ArrayList<>(activePlayers);
            ArrayList<Player> qualifiedPlayers = new ArrayList<>();

            clearScreen();

            System.out.println("\n");
            System.out.println("LIMA-LIMA");
            System.out.println("SHOOTING ROUND " + shootingRound);
            System.out.println();
            System.out.println("Random na ang unang titira...");

            pause(1500);

            while (!roundPlayers.isEmpty()) {
                int randomIndex = (int)(Math.random() * roundPlayers.size());

                Player shooter = roundPlayers.remove(randomIndex);

                clearScreen();

                System.out.println("\n");
                System.out.println("SHOOTING ROUND");
                System.out.println();
                System.out.println("Si ano na");
                System.out.println();
                System.out.println(shooter.name.toUpperCase());

                System.out.println("\nPindutin ang ENTER para tumira...");
                scanner.nextLine();

                clearScreen();

                System.out.println("\n");
                System.out.println("SHOOTING ROUND");
                System.out.println();
                System.out.println(shooter.name.toUpperCase());
                System.out.println();
                System.out.println("Ito na, titira na");

                pause(1000);

                for (int i = 3; i >= 1; i--) {
                    clearScreen();

                    System.out.println("\n");
                    System.out.println("SHOOTING ROUND");
                    System.out.println();
                    System.out.println(shooter.name.toUpperCase());
                    System.out.println();
                    System.out.println(i);

                    pause(800);
                }

                clearScreen();

                System.out.println("\n");
                System.out.println("SHOOTING ROUND");
                System.out.println();
                System.out.println("TUMIRA NA!");

                pause(1000);

                clearScreen();

                System.out.println("\n");
                System.out.println("SHOOTING ROUND");
                System.out.println();
                System.out.println("Wait lang");

                for (int i = 0; i < 5; i++) {
                    System.out.print(". ");
                    pause(600);
                }

                boolean shoot = Math.random() < 0.5;

                if (shoot) {
                    String[] shootLines = {
                        "gagsti lupet!",
                        "edi ikaw na",
                        "chamba",
                        "pwede na",
                        "lakas ng guardian angel mo tol"
                    };

                    int randomLine = (int)(Math.random() * shootLines.length);

                    qualifiedPlayers.add(shooter);

                    clearScreen();

                    System.out.println("\n");
                    System.out.println("SHOOT!");
                    System.out.println();
                    System.out.println(shooter.name.toUpperCase());
                    System.out.println();
                    System.out.println(shootLines[randomLine]);

                } else {
                    String[] missLines = {
                        "HAHAHHAHAHAHAHA",
                        "bawi next g, aydol",
                        "BULOKKKK",
                        "gagi puso lang",
                        "bawi nalang next life"
                    };

                    int randomLine = (int)(Math.random() * missLines.length);

                    clearScreen();

                    System.out.println("\n");
                    System.out.println("MISS!");
                    System.out.println();
                    System.out.println(shooter.name.toUpperCase());
                    System.out.println();
                    System.out.println(missLines[randomLine]);

                    System.out.println("\nHAHAHAHAHA TANGGAL NA");
                }

                System.out.println("\nPindutin ang ENTER para magpatuloy...");
                scanner.nextLine();
            }

            if (qualifiedPlayers.size() == 0) {
                clearScreen();

                System.out.println("\n");
                System.out.println("WALANG NAKAPAG-SHOOT!");
                System.out.println();
                System.out.println("UULITIN ANG ROUND!");

                System.out.println("\nPindutin ang ENTER para ulitin...");
                scanner.nextLine();

            } else if (qualifiedPlayers.size() == 1) {
                activePlayers.clear();
                activePlayers.addAll(qualifiedPlayers);

                declareWinner();
                return;

            } else {
                activePlayers.clear();
                activePlayers.addAll(qualifiedPlayers);

                clearScreen();

                System.out.println("\n");
                System.out.println("MGA NAKAPAG-SHOOT:");
                System.out.println();

                for (Player player : activePlayers) {
                    System.out.println(player.name.toUpperCase());
                }

                System.out.println("\nSila na lang ang maglalaban sa susunod na round!");

                System.out.println("\nPindutin ang ENTER para magpatuloy...");
                scanner.nextLine();
            }

            shootingRound++;
        }
    }

    public void declareWinner() {
        Player winner = activePlayers.get(0);

        winner.balance += playersPool;

        clearScreen();

        System.out.println("\n");
        System.out.println("LIMA-LIMA");
        System.out.println();
        System.out.println("MAY NANALO!");
        System.out.println();
        System.out.println(winner.name.toUpperCase());
        System.out.println();
        System.out.println("Nakuha mo ang buong pusta!");
        System.out.println();
        System.out.println("PHP " + playersPool);
        System.out.println();
        System.out.println("Bagong Puhunan: PHP " + winner.balance);

        System.out.println("\nPindutin ang ENTER para magpatuloy...");
        scanner.nextLine();
    }

    public void showFinalBalances() {
        clearScreen();

        System.out.println("\n");
        System.out.println("LIMA-LIMA");
        System.out.println("FINAL BALANCES");
        System.out.println();

        for (Player player : players) {
            System.out.println(player.name.toUpperCase());
            System.out.println("PHP " + player.balance);
            System.out.println();
        }

        System.out.println("Salamat sa paglalaro!");
    }
}
    