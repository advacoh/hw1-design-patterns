package spookystays;

public class Exorcist extends Handler {

    @Override
    public String handle(Complaint complaint) {
        if (complaint == Complaint.NOISE || complaint == Complaint.POSSESSION) {
            return "Exorcist performed an exorcism.";
        }
        return super.handle(complaint);
    }
}
