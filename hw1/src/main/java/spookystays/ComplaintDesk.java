package spookystays;

public class ComplaintDesk {

    public String handle(String property, Complaint complaint) {
        Handler head = switch (property) {
            case "Castle" -> {
                Handler senior = new SeniorPoltergeist();
                senior.setNext(new Exorcist())
                      .setNext(new LegalDepartment());
                yield senior;
            }
            case "Lighthouse" -> {
                Handler exorcist = new Exorcist();
                exorcist.setNext(new InternGhost())
                        .setNext(new SeniorPoltergeist())
                        .setNext(new LegalDepartment());
                yield exorcist;
            }
            default -> {
                Handler intern = new InternGhost();
                intern.setNext(new SeniorPoltergeist())
                      .setNext(new Exorcist())
                      .setNext(new LegalDepartment());
                yield intern;
            }
        };
        return head.handle(complaint);
    }
}
