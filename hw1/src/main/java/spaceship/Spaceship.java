package spaceship;

/**
 * A custom spaceship, as ordered from the shipyard catalogue.
 * Q6: replace the telescoping constructors with a Builder.
 */
public class Spaceship {

    private String name;
    private Engine engine;
    private int shields;
    private boolean discoBall;
    private boolean catLitterBox;
    private int cupHolders;

    public Spaceship(String name) {
        this(name, Engine.ROCKET);
    }

    public Spaceship(String name, Engine engine) {
        this(name, engine, 0);
    }

    public Spaceship(String name, Engine engine, int shields) {
        this(name, engine, shields, false);
    }

    public Spaceship(String name, Engine engine, int shields, boolean discoBall) {
        this(name, engine, shields, discoBall, false);
    }

    public Spaceship(String name, Engine engine, int shields, boolean discoBall,
                     boolean catLitterBox) {
        this(name, engine, shields, discoBall, catLitterBox, 2);
    }

    public Spaceship(String name, Engine engine, int shields, boolean discoBall,
                     boolean catLitterBox, int cupHolders) {
        this.name = name;
        this.engine = engine;
        this.shields = shields;
        this.discoBall = discoBall;
        this.catLitterBox = catLitterBox;
        this.cupHolders = cupHolders;
    }

    /** Q6: TODO */
    public static Builder builder(String name) {
        throw new UnsupportedOperationException("TODO: Q6");
    }

    /** Q6: TODO */
    public static class Builder {
        public Builder engine(Engine engine) {
            throw new UnsupportedOperationException("TODO: Q6");
        }

        public Builder shields(int shields) {
            throw new UnsupportedOperationException("TODO: Q6");
        }

        public Builder cupHolders(int cupHolders) {
            throw new UnsupportedOperationException("TODO: Q6");
        }

        public Builder withDiscoBall() {
            throw new UnsupportedOperationException("TODO: Q6");
        }

        public Builder withCatLitterBox() {
            throw new UnsupportedOperationException("TODO: Q6");
        }

        public Spaceship build() {
            throw new UnsupportedOperationException("TODO: Q6");
        }
    }

    public String name() { return name; }
    public Engine engine() { return engine; }
    public int shields() { return shields; }
    public boolean hasDiscoBall() { return discoBall; }
    public boolean hasCatLitterBox() { return catLitterBox; }
    public int cupHolders() { return cupHolders; }
}
