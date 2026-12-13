package org.firstinspires.ftc.teamcode.Y2627.Qualifier_I;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.Y2627.Test.DiyaPID;

@Autonomous(name="2026 Autonomous", group="Autonomous 2627")
public class MoveOnlyAuto extends LinearOpMode{

        private DcMotor leftMotor;
        private DcMotor rightMotor;
        private DiyaPID hi = new DiyaPID(4,0,0,telemetry);

    @Override
    public void runOpMode() throws InterruptedException {

        leftMotor = hardwareMap.get(DcMotor.class, "left_drive");
        rightMotor = hardwareMap.get(DcMotor.class, "right_drive");
        leftMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        leftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        waitForStart();

        hi.move(leftMotor,rightMotor,500,48);

    }
}