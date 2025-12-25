package emsi.iir.alertservice.dto;

public class AlertDTO {
    private String city;
    private String type;
    private String message;

    public AlertDTO() {}
    public AlertDTO(String city, String type, String message) {
        this.city = city;
        this.type = type;
        this.message = message;
    }

    // getters & setters
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
