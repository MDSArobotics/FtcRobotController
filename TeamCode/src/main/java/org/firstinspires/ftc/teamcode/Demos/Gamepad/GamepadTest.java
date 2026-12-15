package org.firstinspires.ftc.teamcode.Demos.Gamepad;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


@TeleOp
public class GamepadTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        // set digital channel to input mode.
        telemetry.addData("Gamepad Test", "Initialized");
        telemetry.update();
        // Wait for the game to start (driver presses PLAY)
        waitForStart();

        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            telemetry.addData("Gamepad Test", "Running");
            // Test the left joystick
            if (this.gamepad1.left_stick_button) {
                telemetry.addData("Left Stick Button ", "is pressed");
            }
            if (this.gamepad1.left_stick_y < 0) {
                telemetry.addData("Left Stick Up ", this.gamepad1.left_stick_y);
            }
            if (this.gamepad1.left_stick_y > 0) {
                telemetry.addData("Left Stick Down ", this.gamepad1.left_stick_y);
            }
            if (this.gamepad1.left_stick_x > 0) {
                telemetry.addData("Left Stick Right ", this.gamepad1.left_stick_x);
            }
            if (this.gamepad1.left_stick_x < 0) {
                telemetry.addData("Left Stick Left ", this.gamepad1.left_stick_x);
            }
            // Test the right joystick
            if (this.gamepad1.right_stick_button) {
                telemetry.addData("Right Stick Button ", "is pressed");
            }
            if (this.gamepad1.right_stick_y < 0) {
                telemetry.addData("Right Stick Up ", this.gamepad1.right_stick_y);
            }
            if (this.gamepad1.right_stick_y > 0) {
                telemetry.addData("Right Stick Down ", this.gamepad1.right_stick_y);
            }
            if (this.gamepad1.right_stick_x > 0) {
                telemetry.addData("Right Stick Right ", this.gamepad1.right_stick_x);
            }
            if (this.gamepad1.right_stick_x < 0) {
                telemetry.addData("Right Stick Left ", this.gamepad1.right_stick_x);
            }
            // Test the triggers and bumpers
            if (this.gamepad1.right_bumper) {
                telemetry.addData("Right Bumper ", "is pressed");
            }
            if (this.gamepad1.right_trigger > 0) {
                telemetry.addData("Right Trigger ", this.gamepad1.right_trigger);
            }
            if (this.gamepad1.left_bumper) {
                telemetry.addData("Left Bumper ", "is pressed");
            }
            if (this.gamepad1.left_trigger > 0) {
                telemetry.addData("Left Trigger ", this.gamepad1.left_trigger);
            }
            // Test the Directional Pad
            if (this.gamepad1.dpad_up) {
                telemetry.addData("DPad Up ", "is pressed");
            }
            if (this.gamepad1.dpad_down) {
                telemetry.addData("DPad Down ", "is pressed");
            }
            if (this.gamepad1.dpad_left) {
                telemetry.addData("DPad Left ", "is pressed");
            }
            if (this.gamepad1.dpad_right) {
                telemetry.addData("DPad Right ", "is pressed");
            }
            // Test the Buttons
            if (this.gamepad1.start) {
                telemetry.addData("Start button ", "is pressed");
            }
            if (this.gamepad1.back) {
                telemetry.addData("Back button ", "is pressed");
            }
            if (this.gamepad1.guide) {
                telemetry.addData("Guide button ", "is pressed");
            }
            if (this.gamepad1.a) {
                telemetry.addData("A button ", "is pressed");
            }
            if (this.gamepad1.b) {
                telemetry.addData("B button ", "is pressed");
            }
            if (this.gamepad1.x) {
                telemetry.addData("X button", "is pressed");
            }
            if (this.gamepad1.y) {
                telemetry.addData("Y button ", "is pressed");
            }
            telemetry.update();
        }
    }
}
