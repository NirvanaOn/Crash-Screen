import java.awt.*;
import java.awt.event.KeyEvent;

public class crash {
    private static Robot robot;

    public static void main(String[] args) {
        int durationInSeconds = 30;

        try {
            robot = new Robot();
            long startTime = System.currentTimeMillis();

            while ((System.currentTimeMillis() - startTime) < (durationInSeconds * 1000)) {
                int activity = (int) (Math.random() * 11);

                switch (activity) {
                    case 0:
                        openNotepad();
                        break;
                    case 1:
                        openCalculator();
                        break;
                    case 2:
                        openBrowser();
                        break;
                    case 3:
                        openSettings();
                        break;
                    case 4:
                        openFileManager();
                        break;
                    case 5:
                        openCommandPrompt();
                        break;
                    case 6:
                        openTaskManager();
                        break;
                    case 7:
                        openControlPanel();
                        break;
                    case 8:
                        openWord();
                        break;
                    case 9:
                        openExcel();
                        break;
                    case 10:
                        openPowerPoint();
                        break;
                }
                robot.delay(200);
            }
        } catch (AWTException e) {
            e.printStackTrace();
        }
    }

    private static void openNotepad() {
        try {
            robot.keyPress(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_N);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.delay(100);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void openCalculator() {
        try {
            robot.keyPress(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_R);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_C);
            robot.keyPress(KeyEvent.VK_A);
            robot.keyPress(KeyEvent.VK_L);
            robot.keyPress(KeyEvent.VK_C);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.delay(100);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void openBrowser() {
        try {
            robot.keyPress(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_R);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_O);
            robot.keyPress(KeyEvent.VK_S);
            robot.keyPress(KeyEvent.VK_K);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.delay(250);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void openSettings() {
        try {
            robot.keyPress(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_I);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.delay(100);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void openFileManager() {
        try {
            robot.keyPress(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_E);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.delay(100);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void openCommandPrompt() {
        try {
            robot.keyPress(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_R);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.delay(250);
            robot.keyPress(KeyEvent.VK_C);
            robot.keyPress(KeyEvent.VK_M);
            robot.keyPress(KeyEvent.VK_D);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.delay(250);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void openTaskManager() {
        try {
            robot.keyPress(KeyEvent.VK_W);
            robot.keyPress(KeyEvent.VK_R);
            robot.keyPress(KeyEvent.VK_I);
            robot.keyRelease(KeyEvent.VK_T);
            robot.keyRelease(KeyEvent.VK_E);
            robot.keyRelease(KeyEvent.VK_ENTER);
            robot.delay(200);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void openControlPanel() {
        try {
            robot.keyPress(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_R);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.delay(100);
            robot.keyPress(KeyEvent.VK_C);
            robot.keyPress(KeyEvent.VK_O);
            robot.keyPress(KeyEvent.VK_N);
            robot.keyPress(KeyEvent.VK_T);
            robot.keyPress(KeyEvent.VK_R);
            robot.keyPress(KeyEvent.VK_O);
            robot.keyPress(KeyEvent.VK_L);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.delay(200);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void openWord() {
        try {
            robot.keyPress(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_R);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_W);
            robot.keyPress(KeyEvent.VK_I);
            robot.keyPress(KeyEvent.VK_N);
            robot.keyPress(KeyEvent.VK_W);
            robot.keyPress(KeyEvent.VK_O);
            robot.keyPress(KeyEvent.VK_R);
            robot.keyPress(KeyEvent.VK_D);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.delay(250);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void openExcel() {
        try {
            robot.keyPress(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_R);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_E);
            robot.keyPress(KeyEvent.VK_X);
            robot.keyPress(KeyEvent.VK_C);
            robot.keyPress(KeyEvent.VK_E);
            robot.keyPress(KeyEvent.VK_L);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.delay(200);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void openPowerPoint() {
        try {
            robot.keyPress(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_R);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_P);
            robot.keyPress(KeyEvent.VK_O);
            robot.keyPress(KeyEvent.VK_W);
            robot.keyPress(KeyEvent.VK_E);
            robot.keyPress(KeyEvent.VK_R);
            robot.keyPress(KeyEvent.VK_P);
            robot.keyPress(KeyEvent.VK_N);
            robot.keyPress(KeyEvent.VK_T);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.delay(250);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
