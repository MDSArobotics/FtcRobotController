package org.firstinspires.ftc.teamcode.Test;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;

@TeleOp(name="PracticeDrive-Diya", group="Test")
//@Disabled
public class PracticeTeleOp_Diya extends LinearOpMode {
    int counter = 0;

//    private DcMotor leftMotor = null;
//    private DcMotor rightMotor = null;

    public void runOpMode(){

//        leftMotor = hardwareMap.get(DcMotor.class, "left_drive");
//        rightMotor = hardwareMap.get(DcMotor.class, "right_drive");


        telemetry.addData("*  Left Joystick Up/Down: ", "Drive Forward/Backward");
        telemetry.addData("*  Right Joystick Left/Right ", "Turn Left/Right");
        telemetry.addData("Status","Initialized" );
        telemetry.addData("Fred","Wilma");
        telemetry.update();
        waitForStart();
        while (opModeIsActive()){


//            double leftPower;
//            double rightPower;
//
//            double drive = -gamepad1.left_stick_y;
//            double turn  =  -gamepad1.right_stick_x;
//
//            leftMotor.setDirection(DcMotor.Direction.REVERSE);
//            rightMotor.setDirection(DcMotor.Direction.FORWARD);
//
//            leftPower    = Range.clip(drive + turn, -0.8, 0.8) ;
//            rightPower   = Range.clip(drive - turn, -0.8, 0.8) ;
//
//            leftMotor.setPower(leftPower);
//            rightMotor.setPower(rightPower);

            telemetry.addData("*  Left Joystick Up/Down: ", "Drive Forward/Backward");
            telemetry.addData("*  Right Joystick Left/Right ", counter++);
            telemetry.addData("Status","Running");

            if (counter % 2 == 0){
                telemetry.addData("Diya","Is Progamming");
            }

            telemetry.update();

            sleep(500);




        }

    }
}
