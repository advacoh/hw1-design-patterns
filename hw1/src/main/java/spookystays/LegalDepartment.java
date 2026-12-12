package spookystays;

public class LegalDepartment extends Handler {

    @Override
    public String handle(Complaint complaint) {
        if (complaint == Complaint.REFUND) {
            return "Legal Department sent 400 pages of terms and conditions.";
        }
        return super.handle(complaint);
    }
}
