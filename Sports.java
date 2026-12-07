abstract class Sports {

    private String playerName;
    private String sportName;

    Sports(String playerName, String sportName) {
        this.playerName = playerName;
        this.sportName = sportName;
    }

    public String getPlayerName() {
        return playerName;
    }

    public String getSportName() {
        return sportName;
    }

    abstract void displayDetails();
}

class Cricket extends Sports {

    Cricket(String name) {
        super(name, "Cricket");
    }

    @Override
    void displayDetails() {
        System.out.println("Player: " + getPlayerName());
        System.out.println("Sport: " + getSportName());
    }
}

class Football extends Sports {

    Football(String name) {
        super(name, "Football");
    }

    @Override
    void displayDetails() {
        System.out.println("Player: " + getPlayerName());
        System.out.println("Sport: " + getSportName());
    }
}