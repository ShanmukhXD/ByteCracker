import java.util.*;

class Game {
    int length;
    String secretWord;
    char board[];

    Game() {
        length = 0;
        secretWord = "";
    }

    void getWord() {
        Random random = new Random();
        String words[] = {"PROGRAMMING", "JAVA", "PYTHON", "COMPILER", "INTERPRETER",
                "ALGORITHM", "VARIABLE", "MONITOR", "KEYBOARD", "MOUSE"};
        secretWord = words[random.nextInt(words.length)];
    }

    void getLength() {
        length = secretWord.length();
    }

    void fillBoard() {
        board = new char[length];
        for (int i = 0; i < length; i++) {
            board[i] = '_';
        }
    }

    void printBoard() {
        for (int i = 0; i < length; i++) {
            System.out.print(board[i] + " ");
        }
        System.out.println();
    }

    boolean scanBoard() {
        for (int i = 0; i < length; i++) {
            if (board[i] == '_') {
                return false;
            }
        }
        return true;
    }

    void input() {
        Scanner sc = new Scanner(System.in);
        int lives = getDifficulty();

        while (lives > 0) {
            System.out.println("LIVES: " + lives);
            printBoard();
            System.out.print("Enter your guess: ");
            char let = sc.next().toUpperCase().charAt(0);

            boolean foundCorrectLetter = false;
            for (int i = 0; i < length; i++) {
                if (let == secretWord.charAt(i)) {
                    if (board[i] == '_') {
                        board[i] = let;
                        foundCorrectLetter = true;
                    } else {
                        foundCorrectLetter = true;
                    }
                }
            }

            if (!foundCorrectLetter) {
                lives--;
            }

            if (scanBoard()) {
                printBoard();
                System.out.println("You guessed the word!");
                return;
            }
        }
        System.out.println("You were unable to guess the word within lives. The word was: " + secretWord);
    }

    int getDifficulty() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("=============MENU===============\n1. Easy (8 lives)\n2. Medium (6 lives)\n3. Difficult (4 lives)");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            switch (ch) {
                case 1:
                    return 8;
                case 2:
                    return 6;
                case 3:
                    return 4;
                default:
                    System.out.println("INVALID CHOICE. TRY AGAIN.");
            }
        }
    }

    public static void main(String args[]) {
        Game ob = new Game();
        ob.getWord();
        ob.getLength();
        ob.fillBoard();
        ob.input();
    }
}