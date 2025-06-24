public class Complaint {
    private final int id;
    private final String detail;
    private String status;
    private String soln;

    public Complaint(int id, String detail) {
        this.id = id;
        this.detail = detail;
        this.status = "Pending";
        this.soln = "";
    }
    public int getId() {
        return id;
    }
    public String getDetail() {
        return detail;
    }
    public String getStatus() {
        return status;
    }
    public String getsoln() {
        return soln;
    }
    public void resolve(String soln) {
        this.status = "Resolved";
        this.soln = soln;
    }
}