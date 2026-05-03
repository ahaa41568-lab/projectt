public class Match {
    public void simulate(Player[] players) {
        System.out.println("--- Match Simulation Started ---");
        for (Player p : players) {
            p.showRole(); 
            p.training();
        }
    }
}