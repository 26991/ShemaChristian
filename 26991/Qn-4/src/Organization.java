public class Organization extends Entity {
    private String orgName;
    private String address;
    private String contactEmail;
    public Organization(int id, String orgName, String address, String contactEmail) {
        super(id);
        this.orgName = orgName;
        this.address = address;
        setContactEmail(contactEmail);
    }
    public void setContactEmail(String contactEmail) {
        if (!contactEmail.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$"))
            System.out.println("Invalid contact email");
        this.contactEmail = contactEmail;
    }
}
