public class SportsClub {
    private String name;
    private String city;
    private Sport sport;

    public SportsClub(String name, String city, Sport sport) {
        this.name = name;
        this.city = city;
        this.sport = sport;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Sport getSport() {
        return sport;
    }

    public void setSport(Sport sport) {
        this.sport = sport;
    }

    public void displayInfo() {
        System.out.println("Club: " + name);
        System.out.println("City: " + city);
        System.out.println("Club sport: " + sport.getName());
    }
}
