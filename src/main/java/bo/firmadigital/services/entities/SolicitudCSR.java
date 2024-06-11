package bo.firmadigital.services.entities;

public class SolicitudCSR {
    private String jwt;
    private String slot;
    private String label;
    private String pin;
    private String payload;

    public String getJWT() {
        return jwt;
    }
    public void setJWT(String jwt) {
        this.jwt = jwt;
    }

    public String getSlot() {
        return slot;
    }
    public void setSlot(String slot) {
        this.slot = slot;
    }

    public String getLabel() {
        return label;
    }
    public void setLabel(String label) {
        this.label = label;
    }

    public String getPin() {
        return pin;
    }
    public void setPin(String pin) {
        this.pin = pin;
    }

    public String getPayload() {
        return payload;
    }
    public void setPayload(String payload) {
        this.payload = payload;
    }
}
