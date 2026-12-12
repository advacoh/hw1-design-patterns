package spookystays;

public abstract class Handler {

    private Handler next;

    /** Links {@code next} after this handler and returns {@code next}, so calls can be chained. */
    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }

    /** Forwards a complaint that the current handler could not handle. */
    public String handle(Complaint complaint) {
        if (next != null) {
            return next.handle(complaint);
        }
        return "Nobody handles " + complaint + ". Have you tried screaming?";
    }
}
