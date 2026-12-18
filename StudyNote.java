public class StudyNote {
    public String id;
    public String subject;   // mon hoc
    public String title;     // tieu de ghi chu
    public String content;   // noi dung tom tat

    public StudyNote() {}

    public StudyNote(String id, String subject, String title, String content) {
        this.id = id;
        this.subject = subject;
        this.title = title;
        this.content = content;
    }

    public void printNote() {
        System.out.println("[" + subject + "] " + title + " - " + content);
    }
}
