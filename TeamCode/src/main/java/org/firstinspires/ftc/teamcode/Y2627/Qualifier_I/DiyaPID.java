package org.firstinspires.ftc.teamcode.Y2627.Qualifier_I;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class DiyaPID {

    public final static double errorTolerance = Math.toRadians(5);
    public final static double wheelRadius = 48.0;
    public double KP;
    public double KI;
    public double KD;
    private Telemetry telemetry;

    public DiyaPID(double KP, double KI, double KD, Telemetry telemetry){
        this.KP = KP;
        this.KI = KI;
        this.KD = KD;
        this.telemetry = telemetry;
    }

    public void move(DcMotor left, DcMotor right, double goal, double radius){

        goal /= radius;
        double leftPosition = Math.toRadians(left.getCurrentPosition());
        goal += leftPosition;

        double error;

        do {

            leftPosition = Math.toRadians(left.getCurrentPosition());
            error = goal - leftPosition;
            double pOutput = error * KP;
            left.setPower(pOutput);
            right.setPower(pOutput);
            telemetry.addData("error ",error);
            telemetry.addData("pOutput ",pOutput);
            telemetry.update();

        } while(Math.abs(error) > errorTolerance);

        telemetry.addData("done loop",0);
        telemetry.update();

        left.setPower(0);
        right.setPower(0);

    }

}
