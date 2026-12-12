package spookystays;

public class SeniorPoltergeist extends Handler {

    @Override
    public String handle(Complaint complaint) {
        if (complaint == Complaint.NOISE || complaint == Complaint.FLYING_FURNITURE) {
            return "Senior Poltergeist made it stop.";
        }
        return super.handle(complaint);
    }
}
