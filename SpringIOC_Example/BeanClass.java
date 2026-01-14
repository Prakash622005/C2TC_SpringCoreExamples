public class BeanClass {

    private String message;

    public void setMessage(String message) {
        this.message = message;
    }

    public void displayMessage() {
        System.out.println("Message from Bean: " + message);
    }
}
