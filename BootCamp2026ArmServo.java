/**
 * BootCamp 2026 - Arm Servo code
 * There are 4 methods in this file
 * - init()
 * - start()
 * - loop()
 * - moveArmServo()
 * First focus on the moveArmServo() code, and answer the comments marked with QUESTIONS FOR YOU.
 * Then read over the rest of the file and answer the comments marked with BONUS QUESTION FOR YOU.
 */

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp(name="ArmServo", group="BootCamp 2026")
public class BootCamp2026ArmServo extends OpMode
{
    // runtime is a clock, helpful to keep track how long time has passed
    private ElapsedTime runtime = new ElapsedTime();

    // Declare the armServo servo motor here
    // Names should be descriptive - armServo clearly says "the servo for the arm"
    // This helps keep your code easy to read if you add any other servos in the future
    private Servo armServo = null;

    // We use SCREAMING_SNAKE_CASE and the final modifier to make a constant (a number that never changes while the program runs)
    // We use descriptive names to make it obvious what we're using the constant for
    // If you don't make a constant and just leave the number hardcoded right in your method,
    // it's hard to remember why you chose that number. We call those "magic numbers"
    // BONUS QUESTION FOR YOU: I left one magic number that needs to be refactored (cleaned up) to use a constant. Can you clean that for me?
    private final double ARM_SERVO_MIN_POSITION = 0.0;
    private final double ARM_SERVO_MAX_POSITION = 1.0;

    private double armServoPosition = 0.5;

    /*
     * Code to run ONCE when the driver hits INIT
     */
    @Override
    public void init() {
        telemetry.addData("Status", "Initialized");

        // Initialize the hardware variables. Note that the strings used here as parameters
        // to 'get' must correspond to the names assigned during the robot configuration
        // step (using the FTC Robot Controller app on the driver hub).
        armServo = hardwareMap.get(Servo.class, "armServo");

        // Tell the driver that initialization is complete.
        telemetry.addData("Status", "Initialized");
    }

    /*
     * Code to run ONCE when the driver hits START
     */
    @Override
    public void start() {
        runtime.reset();
    }

    /*
     * Code to run REPEATEDLY after the driver hits START but before they hit STOP
     */
    @Override
    public void loop() {
        // Call the moveArmServo method
        moveArmServo();

        // BONUS QUESTION FOR YOU:
        // We chose to keep the code organized by writing all the servo code inside a method, even though it was optional
        // This helps when the code gets complex in the future
        // Let's pretend we didn't use a method and we wrote more code. Can you describe a bug that might happen in your code?

        // Show the elapsed game time
        telemetry.addData("Status", "Run Time: " + runtime.toString());

        telemetry.update();
    }

    /**
     * All the logic for moving the armServo should be inside this method
     * Methods should be named with a "verb" (ex. move) and a "noun" (ex. ArmServo)
     * to be clear and descriptive. They should also be camelCase
     */
    public void moveArmServo() {

        // QUESTIONS FOR YOU:
        // Let's read this method to learn what it does
        // 1. Some of this code runs only when the user is actively using their gamepad controller
        //    a. Which lines of code runs when the user actively presses buttons?
        //    b. Which lines of code constantly runs (even when the user presses nothing)?
        // 2. Let's understand this armServoPosition variable
        //    a. What type of variable is armServoPosition? What value is armServoPosition set to when the program starts?
        //    b. armServoPosition is used in 3 lines of code. Only 1 will make your robot move. Which line is that? What does that line do?
        //    c. armServoPosition is changed in multiple spots. Look at the lines from question 1a. What will the robot do when the user presses buttons on the gamepad?
        //    d. How is armServoPosition changed on the lines of code from question 1b? Why do we need this code?

        if (gamepad1.cross) {
            armServoPosition -= 0.05;
        }

        if (gamepad1.circle) {
            // QUESTIONS FOR YOU:
            // 3. In the gamepad1.cross if-block, I already added armServoPosition -= 0.05; to decrease armServoPosition by 0.05 each loop
            //    What line do you add here to make the armServo increase by 0.05?

        }

        if (armServoPosition < ARM_SERVO_MIN_POSITION) {
            armServoPosition = ARM_SERVO_MIN_POSITION;
        } else if (armServoPosition > ARM_SERVO_MAX_POSITION) {
            armServoPosition = ARM_SERVO_MAX_POSITION;
        }

        armServo.setPosition(armServoPosition);

        // QUESTIONS FOR YOU:
        // 4. telemetry is the data that shows up on your driver hub
        //    It's very helpful when you need to test your code out!
        //    In this case, we want to know if the number we chose moves the servo where we want
        //    Add this line of code under this comment:
        //
        //    telemetry.addData(SOMETHING_1, SOMETHING_2);
        //
        //    You'll need to replace SOMETHING_1 and SOMETHING_2 with your own code!
        //    What should you replace them with?
        //    Hints:
        //    - SOMETHING_1 always is a string. Try replacing it with "Hello" to start
        //    - SOMETHING_2 can be anything (string, boolean, int, double, variable, function). Try replacing it with 123 to start
        //    - There are other examples of telemetry.addData you can copy from

        // <QUESTION 4 ANSWER GOES HERE>

        // 5. Calibrate your servo (with a screwdriver!)
        //    Servos are different than DC Motors. Servos (in "servo mode") only have a limited range of movement.
        //    (Servos in "continuous mode" can spin forever. This is nice for wheels, but not as good for claws)
        //    If you mounted pieces to your servo before calibrating, there's a high chance your piece is in the wrong position!
        //    You can't fix this in code, you need a screwdriver
        //
        //    BEFORE RUNNING YOUR CODE:
        //      Remove the servo horn screw (the tiny screw) that attaches the servo horn (the metal plate) to the shaft of the servo motor. Then remove the servo horn
        //      This will prevent damage to the servo motor and your robot when the servo spins around unpredictably
        //
        //    Now start your code
        //    a. Your servo will move to a random position when the code starts. Which line of code is causing that? What armServoPosition value is that?
        //    b. Press and hold the cross (X) button on your gamepad until armServoPosition is 0.0. Did your servo spin clockwise or counterclockwise?
        //    c. Press and hold the circle (o) button on your gamepad until armServoPosition is 1.0. Did your servo spin clockwise or counterclockwise?
        //    d. Stop and restart the code. Let the servo spin to its starting position. Re-attach the servo horn
        //    e. Press and hold the cross button until your arm is at the minimum safest position. What number should you change ARM_SERVO_MIN_POSITION to?
        //    f. Press and hold the circle button until your arm is at the maximum safest position. What number should you change ARM_SERVO_MAX_POSITION to?
    }
}
