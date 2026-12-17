public class Banner {
    // ANSI Color Codes
    public static final String RESET = "\u001B[0m";
    public static final String CYAN = "\u001B[36m";
    public static final String GREEN = "\u001B[32m";

    public static void showBootScreen() throws InterruptedException {
        // Clear terminal screen
        System.out.print("\033[H\033[2J");
        System.out.flush();

        String logo = """
             __  __                             ____              _    
            |  \\/  | ___  ___ _ __  _   _ ___  | __ )  __ _ _ __ | | __
            | |\\/| |/ _ \\/ _ \\ '_ \\| | | / __| |  _ \\ / _` | '_ \\| |/ /
            | |  | |  __/  __/ | | | |_| \\__ \\ | |_) | (_| | | | |   < 
            |_|  |_|\\___|\\___|_| |_|\\__,_|___/ |____/ \\__,_|_| |_|_|\\_\\
            """;

        System.out.println(CYAN + logo + RESET);

        // Spinner animation using \r to overwrite the same line
        String[] spinner = {"|", "/", "-", "\\"};
        for (int i = 0; i < 15; i++) {
            System.out.print("\r" + GREEN + "Initializing Teller Terminal... " + spinner[i % 4] + RESET);
            Thread.sleep(100); 
        }
        System.out.println("\rTerminal Ready.                         \n");
    }

    public static void main(String[] args) throws InterruptedException {
        showBootScreen();
    }
}

