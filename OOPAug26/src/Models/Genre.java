package Models;

public class Genre {
    String name;
    String description;

//    Constructor for initialization.

    public Genre(String name, String description) {
        this.name = name;
        this.description = description;
    }

//Getter gets the value as input. Setter is used for changing or setting initial value.

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
