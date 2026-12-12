package spookystays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Public tests for Q2. The ComplaintDesk tests pass on the starter code: keep them green. */
class ComplaintDeskTest {

    private final ComplaintDesk desk = new ComplaintDesk();

    @Test
    void manorRoutesEveryComplaint() {
        assertEquals("Intern Ghost oiled the chains.", desk.handle("Manor", Complaint.NOISE));
        assertEquals("Senior Poltergeist made it stop.", desk.handle("Manor", Complaint.FLYING_FURNITURE));
        assertEquals("Exorcist performed an exorcism.", desk.handle("Manor", Complaint.POSSESSION));
        assertEquals("Legal Department sent 400 pages of terms and conditions.",
                desk.handle("Manor", Complaint.REFUND));
    }

    @Test
    void castleSkipsTheIntern() {
        assertEquals("Senior Poltergeist made it stop.", desk.handle("Castle", Complaint.NOISE));
    }

    @Test
    void lighthouseCallsTheExorcistFirst() {
        assertEquals("Exorcist performed an exorcism.", desk.handle("Lighthouse", Complaint.NOISE));
    }

    @Test
    void nobodyCares() {
        assertEquals("Nobody handles NOT_SCARY_ENOUGH. Have you tried screaming?",
                desk.handle("Manor", Complaint.NOT_SCARY_ENOUGH));
    }

    @Test
    void handChainedHandlers() {
        Handler head = new LegalDepartment();
        head.setNext(new SeniorPoltergeist());
        assertEquals("Legal Department sent 400 pages of terms and conditions.", head.handle(Complaint.REFUND));
        assertEquals("Senior Poltergeist made it stop.", head.handle(Complaint.NOISE));
        assertEquals("Nobody handles POSSESSION. Have you tried screaming?", head.handle(Complaint.POSSESSION));
    }

    @Test
    void setNextReturnsTheNextHandler() {
        Handler intern = new InternGhost();
        Handler exorcist = new Exorcist();
        assertSame(exorcist, intern.setNext(exorcist));
    }
}
