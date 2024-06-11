package bo.firmadigital.services.entities;

public class Solicitud {
    private String jwt;
    private String slot;
    private String label;
    private String pin;
    private boolean bloquear = false;
    private String base64;

    public String getSlot() {
        return slot;
    }
    public void setSlot(String slot) {
        this.slot = slot;
    }

    public String getJWT() {
        return jwt;
    }
    public void setJWT(String jwt) {
        this.jwt = jwt;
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

    public boolean isBloquear() {
        return bloquear;
    }
    public void setBloquear(boolean bloquear) {
        this.bloquear = bloquear;
    }

    public String getBase64() {
        return base64;
    }

    public void setBase64(String base64) {
        this.base64 = base64;
    }
}
