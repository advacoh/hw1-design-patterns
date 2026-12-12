package spookystays;

public class InternGhost extends Handler {

    @Override
    public String handle(Complaint complaint) {
        if (complaint == Complaint.NOISE) {
            return "Intern Ghost oiled the chains.";
        }
        return super.handle(complaint);
    }
}
