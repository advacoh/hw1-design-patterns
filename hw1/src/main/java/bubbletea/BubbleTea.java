package bubbletea;

/** The original menu. One subclass per combination. It did not scale. */
public abstract class BubbleTea {
    public abstract String description();

    /** Price in agorot (100 agorot = 1 shekel). */
    public abstract int price();
}
