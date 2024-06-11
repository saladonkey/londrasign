package bo.firmadigital.services.entities;

public class P12 {
    private String path;
    public String getPath() {
        return path;
    }
    public void setPath(String path) {
        this.path = path;
    }
    private String label;
    public String getLabel() {
        return label;
    }
    public void setLabel(String label) {
        this.label = label;
    }
    private String pin;
    public String getPin() {
        return pin;
    }
    public void setPin(String pin) {
        this.pin = pin;
    }
    private boolean bloquear = false;
    public boolean isBloquear() {
        return bloquear;
    }
    public void setBloquear(boolean bloquear) {
        this.bloquear = bloquear;
    }
    private String base64;
    public String getBase64() {
        return base64;
    }
    public void setBase64(String base64) {
        this.base64 = base64;
    }
}
