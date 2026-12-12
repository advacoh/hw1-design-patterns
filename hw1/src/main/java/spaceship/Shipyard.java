package spaceship;

/** Real orders from the shipyard. Quick: which boolean is the disco ball? */
public class Shipyard {
    public static void main(String[] args) {
        Spaceship nugget = new Spaceship("Nebula Nugget", Engine.WARP, 1, true, false, 12);
        Spaceship catamaran = new Spaceship("Cat-amaran", Engine.ION, 3, false, true);
        Spaceship oops = new Spaceship("", Engine.ROCKET, -4);

        System.out.println(nugget.name() + " has warp and " + nugget.shields() + " shield(s). Good luck.");
        System.out.println(catamaran.name() + " has a litter box: " + catamaran.hasCatLitterBox());
        System.out.println("A ship with no name and " + oops.shields() + " shields left the factory.");
    }
}
