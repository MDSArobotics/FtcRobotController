package org.firstinspires.ftc.teamcode.Demos.TetrixBot;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp(name = "Tetrix_Arm_StateMachine_Example")
public class Tetrix_Arm_StateMachine_Example extends LinearOpMode {

    private enum State {
        IDLE,
        EXTEND,
        DROP,
        RETRACT,
        DONE
    }

    private State currentState = State.IDLE;
    private final ElapsedTime stateTimer = new ElapsedTime();

    private DcMotor armMotor;
    private Servo clawServo;

    @Override
    public void runOpMode() {
        armMotor = hardwareMap.get(DcMotor.class, "arm");
        clawServo = hardwareMap.get(Servo.class, "claw");

        armMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        armMotor.setTargetPosition(0);
        armMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        waitForStart();
        setState(State.IDLE);

        while (opModeIsActive()) {
            updateStateMachine();

            telemetry.addData("State", currentState);
            telemetry.addData("State Time (s)", stateTimer.seconds());
            telemetry.addData("Arm Pos", armMotor.getCurrentPosition());
            telemetry.update();
        }
    }

    private void updateStateMachine() {
        switch (currentState) {
            case IDLE:
                if (gamepad1.a) {
                    armMotor.setTargetPosition(800);
                    armMotor.setPower(0.6);
                    setState(State.EXTEND);
                }
                break;

            case EXTEND:
                if (!armMotor.isBusy() || stateTimer.seconds() > 2.5) {
                    armMotor.setPower(0.0);
                    clawServo.setPosition(0.8);
                    setState(State.DROP);
                }
                break;

            case DROP:
                if (stateTimer.seconds() >= 0.4) {
                    armMotor.setTargetPosition(0);
                    armMotor.setPower(0.5);
                    setState(State.RETRACT);
                }
                break;

            case RETRACT:
                if (!armMotor.isBusy() || stateTimer.seconds() > 2.5) {
                    armMotor.setPower(0.0);
                    setState(State.DONE);
                }
                break;

            case DONE:
                if (gamepad1.b) {
                    setState(State.IDLE);
                }
                break;
        }
    }

    private void setState(State nextState) {
        currentState = nextState;
        stateTimer.reset();
    }
}
