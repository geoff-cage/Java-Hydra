public class UIControl {
    private boolean isEnabled = true;

    // this is a constructor
    public UIControl(boolean isEnabled) {
        this.isEnabled = isEnabled;
//        System.out.println("UIControl");
    }

    public void enable(){
        isEnabled = true;
    }

    public void disable(){
        isEnabled = false;
    }

    public boolean isEnabled() {
        return isEnabled;
    }

}
