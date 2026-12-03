package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class VariablesPractice extends OpMode {
    @Override
    public void init() {
        int teamNumber = 12345;
        double motorSpeed = 0.115;
        boolean clawClosed = true;
        String teamName = "Co-Ordinate FTC";
        int motorAngle = 117;

        telemetry.addData("Team Number", teamNumber);
        telemetry.addData("Motor Speed", motorSpeed);
        telemetry.addData("Is claw closed", clawClosed);
        telemetry.addData("Team Name", teamName);
        telemetry.addData("Motor Angle", motorAngle);
    }

    @Override
    public void loop() {

    }
    /*
    Second Lesson: Variables
    Most common FTC programming data types:
    1.int, short for integer, a whole number, like 6.
    2.double, for decimal numbers, like 4.5.
    3.boolean, true or false ONLY.
    4.String, for text. String is a class, so it is the only 'variable type' beginning with capital.
     */
}
