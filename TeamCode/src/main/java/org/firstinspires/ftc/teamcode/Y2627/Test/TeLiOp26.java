package org.firstinspires.ftc.teamcode.Y2627.Test;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;

@TeleOp(name="2026 TeleOp", group="TeleOp 2627")
public class TeLiOp26 extends LinearOpMode {

    private DcMotor leftMotor = null;
    private DcMotor rightMotor = null;
    private DcMotor launchMotor = null;
    private DcMotor mysteryMotor = null;
    private CRServo rightServo = null;
    private CRServo leftServo = null;
    private CRServo mysteryServo = null;
    private double speed = 0.8;

    public void runOpMode(){

        leftMotor = hardwareMap.get(DcMotor.class, "left_drive");
        rightMotor = hardwareMap.get(DcMotor.class, "right_drive");
        launchMotor = hardwareMap.get(DcMotor.class, "hi");
        mysteryMotor = hardwareMap.get(DcMotor.class, "nextmotor");
        leftServo = hardwareMap.get(CRServo.class, "leftservo");
        rightServo = hardwareMap.get(CRServo.class, "rightservo");
        mysteryServo = hardwareMap.get(CRServo.class, "lastservo");

        leftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        rightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        launchMotor.setDirection(DcMotor.Direction.FORWARD);
        launchMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        launchMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        launchMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        launchMotor.setPower(0.0);

        mysteryMotor.setDirection(DcMotor.Direction.FORWARD);
        mysteryMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        mysteryMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        mysteryMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        mysteryMotor.setPower(0.0);

        waitForStart();

        telemetry.addData("Starting code", 0);
        telemetry.update();

        while (opModeIsActive()){

            telemetry.addData("Running code",0);
            telemetry.update();

            double leftPower;
            double rightPower;
            double launchPower;
            double mysteryPower;

            double drive = -gamepad1.left_stick_y;
            double turn  =  gamepad1.right_stick_x;

            leftMotor.setDirection(DcMotor.Direction.REVERSE);
            rightMotor.setDirection(DcMotor.Direction.FORWARD);

            if(gamepad1.aWasReleased()){
                speed+=0.1;
            }

            if(gamepad1.bWasReleased()){
                speed-=0.1;
            }

            leftPower    = Range.clip(drive + turn, -speed, speed) ;
            rightPower   = Range.clip(drive - turn, -speed, speed) ;

            leftMotor.setPower(leftPower);
            rightMotor.setPower(rightPower);

            double launch = gamepad2.left_stick_y;
            double doWhatever = gamepad2.right_stick_y;

            launchPower = Range.clip(launch, -0.6, 0.6);
            mysteryPower = Range.clip(doWhatever, -0.6, 0.6);

            launchMotor.setPower(launchPower);
            mysteryMotor.setPower(mysteryPower);

            if (gamepad2.y){
                leftServo.setPower(1.0);
                rightServo.setPower(-1.0);
            }
            else{
                leftServo.setPower(0.0);
                rightServo.setPower(0.0);
            }

            if (gamepad2.x){
                mysteryServo.setPower(1.0);
            }
            else {
                mysteryServo.setPower(0.0);
            }

        }

    }
}
