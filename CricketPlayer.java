public class CricketPlayer 
{
    private String name;
    private int age;
    private int totalRuns;
    private int totalBoundaries;
    private String teamName;
    public CricketPlayer(String name, int age, int totalRuns, int totalBoundaries, String teamName) 
    {
        this.name = name;
        this.age = age;
        this.totalRuns = totalRuns;
        this.totalBoundaries = totalBoundaries;
        this.teamName = teamName;
    }
    public String toString() 
    {
        return name + " (" + age + ") - Runs: " + totalRuns + ", Boundaries: " + totalBoundaries + ", Team: " + teamName;
    }
    public boolean equals(Object obj) 
    {
        if (this==obj) 
        {
            return true;
        }
        if (obj==null||getClass()!=obj.getClass()) 
        {
            return false;
        }
        CricketPlayer player = (CricketPlayer) obj;
        return name.equals(player.name) && teamName.equals(player.teamName);
    }
    public static void main(String[] args) 
    {
        CricketPlayer player1 = new CricketPlayer("Virat Kohli", 36, 18000, 1000, "India");
        CricketPlayer player2 = new CricketPlayer("Rohit Sharma", 37, 13000, 1100, "India");
        System.out.println(player1.toString());
        System.out.println(player2.toString());
        System.out.println(player1.equals(player2));
    }
}