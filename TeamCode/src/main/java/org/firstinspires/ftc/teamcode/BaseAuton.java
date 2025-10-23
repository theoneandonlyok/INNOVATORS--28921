package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous(name = "BasicAuton")
public class BaseAuton extends LinearOpMode {
    DcMotor fl, fr, bl, br;

    @Override
    public void runOpMode() {
        // Initialize hardware from the robot's configuration.
        fl = hardwareMap.get(DcMotor.class, "fl"); // Front Left Motor
        fr = hardwareMap.get(DcMotor.class, "fr"); // Front Right Motor
        bl = hardwareMap.get(DcMotor.class, "bl"); // Back Left Motor
        br = hardwareMap.get(DcMotor.class, "br"); // Back Right Motor

        // Reverse the right side motors for forward movement.
        fr.setDirection(DcMotorSimple.Direction.REVERSE);
        br.setDirection(DcMotorSimple.Direction.REVERSE);

        // --- ENCODER SETUP ---
        // Stop and reset the encoders. This sets the current position to 0. [1, 2]
        fl.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        fr.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        bl.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        br.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        // Set the motors to run using the encoders, so we can read their position. [1, 2]
        fl.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        fr.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        bl.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        br.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // Set brake behavior.
        fl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        fr.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        br.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addData("Status", "Initialized and Ready");
        telemetry.addData(">", "Press Play to start.");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            // CODE HERE

            // --- DRIVE FORWARD 1000 TICKS ---
            // You will need to determine this value experimentally for your robot.
            // For example: forBack(0.5, 1000);  Drive forward 1000 ticks at 50% power
            forBack(1, 1000);

            // You can add more movements here. For example:
            // drive(-0.5, 500); // Drive backward 500 ticks at 50% power
        }
    }

    /**
     * Drives the robot forward or backward for a specific number of encoder ticks.
     * @param power The power to set for the motors (from -1.0 to 1.0).
     * @param ticks The number of encoder ticks to travel.
     */
    public void forBack(double power, int ticks) {
        if (!opModeIsActive()) return;
        ticks *= 27;
        // Set the target position for each motor.
        // We add the target to the *current* position to make movements sequential.
        fl.setTargetPosition(fl.getCurrentPosition() + ticks);
        fr.setTargetPosition(fr.getCurrentPosition() + ticks);
        bl.setTargetPosition(bl.getCurrentPosition() + ticks);
        br.setTargetPosition(br.getCurrentPosition() + ticks);

        // Switch the motors to RUN_TO_POSITION mode. [2]
        fl.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        fr.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        bl.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        br.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        // Set the motor power. The controller will use this power to reach the target.
        fl.setPower(Math.abs(power));
        fr.setPower(Math.abs(power));
        bl.setPower(Math.abs(power));
        br.setPower(Math.abs(power));

        // Loop until all motors have reached their target position.
        // The isBusy() method returns true while the motor is still moving. [4]
        while (opModeIsActive() && (fl.isBusy() || fr.isBusy() || bl.isBusy() || br.isBusy())) {
            // Display telemetry information about the movement.
            telemetry.addData("Status", "Driving to position");
            telemetry.addData("Target Ticks", ticks);
            telemetry.addData("Front Left", "%d / %d", fl.getCurrentPosition(), fl.getTargetPosition());
            telemetry.addData("Front Right", "%d / %d", fr.getCurrentPosition(), fr.getTargetPosition());
            telemetry.update();
        }

        // Stop all motion once the target is reached.
        fl.setPower(0);
        fr.setPower(0);
        bl.setPower(0);
        br.setPower(0);

        // Switch back to RUN_USING_ENCODER mode for the next command or teleop control.
        fl.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        fr.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        bl.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        br.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
    public void strafe(double power, int ticks) {
        if (!opModeIsActive()) return;

        // Set the target position for each motor.
        // We add the target to the *current* position to make movements sequential.
        fl.setTargetPosition(fl.getCurrentPosition() + ticks);
        fr.setTargetPosition(fr.getCurrentPosition() + ticks);
        bl.setTargetPosition(bl.getCurrentPosition() + ticks);
        br.setTargetPosition(br.getCurrentPosition() + ticks);

        // Switch the motors to RUN_TO_POSITION mode. [2]
        fl.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        fr.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        bl.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        br.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        // Set the motor power. The controller will use this power to reach the target.
        fl.setPower(Math.abs(power));
        fr.setPower(Math.abs(-power));
        bl.setPower(Math.abs(-power));
        br.setPower(Math.abs(power));

        // Loop until all motors have reached their target position.
        // The isBusy() method returns true while the motor is still moving. [4]
        while (opModeIsActive() && (fl.isBusy() || fr.isBusy() || bl.isBusy() || br.isBusy())) {
            // Display telemetry information about the movement.
            telemetry.addData("Status", "Driving to position");
            telemetry.addData("Target Ticks", ticks);
            telemetry.addData("Front Left", "%d / %d", fl.getCurrentPosition(), fl.getTargetPosition());
            telemetry.addData("Front Right", "%d / %d", fr.getCurrentPosition(), fr.getTargetPosition());
            telemetry.update();
        }

        // Stop all motion once the target is reached.
        fl.setPower(0);
        fr.setPower(0);
        bl.setPower(0);
        br.setPower(0);

        // Switch back to RUN_USING_ENCODER mode for the next command or teleop control.
        fl.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        fr.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        bl.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        br.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
    public void rotate(double power, int ticks) {
        if (!opModeIsActive()) return;

        // Set the target position for each motor.
        // We add the target to the *current* position to make movements sequential.
        fl.setTargetPosition(fl.getCurrentPosition() + ticks);
        fr.setTargetPosition(fr.getCurrentPosition() + ticks);
        bl.setTargetPosition(bl.getCurrentPosition() + ticks);
        br.setTargetPosition(br.getCurrentPosition() + ticks);

        // Switch the motors to RUN_TO_POSITION mode. [2]
        fl.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        fr.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        bl.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        br.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        // Set the motor power. The controller will use this power to reach the target.
        fl.setPower(Math.abs(power));
        fr.setPower(Math.abs(-power));
        bl.setPower(Math.abs(power));
        br.setPower(Math.abs(-power));

        // Loop until all motors have reached their target position.
        // The isBusy() method returns true while the motor is still moving. [4]
        while (opModeIsActive() && (fl.isBusy() || fr.isBusy() || bl.isBusy() || br.isBusy())) {
            // Display telemetry information about the movement.
            telemetry.addData("Status", "Driving to position");
            telemetry.addData("Target Ticks", ticks);
            telemetry.addData("Front Left", "%d / %d", fl.getCurrentPosition(), fl.getTargetPosition());
            telemetry.addData("Front Right", "%d / %d", fr.getCurrentPosition(), fr.getTargetPosition());
            telemetry.update();
        }

        // Stop all motion once the target is reached.
        fl.setPower(0);
        fr.setPower(0);
        bl.setPower(0);
        br.setPower(0);

        // Switch back to RUN_USING_ENCODER mode for the next command or teleop control.
        fl.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        fr.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        bl.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        br.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
}
