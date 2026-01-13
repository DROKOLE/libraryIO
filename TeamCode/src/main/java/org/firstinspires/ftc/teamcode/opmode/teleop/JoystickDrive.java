package org.firstinspires.ftc.teamcode.opmode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.hardware.DriveHardware;

@TeleOp(name = "Joystick Drive", group = "Drive")
public class JoystickDrive extends LinearOpMode {
    private final DriveHardware driveHardware = new DriveHardware();

    @Override
    public void runOpMode() {
        driveHardware.init(hardwareMap);
        telemetry.addLine("Ready for joystick drive");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            double forward = -gamepad1.left_stick_y;
            double turn = gamepad1.right_stick_x;

            driveHardware.setDrivePower(forward, turn);

            telemetry.addData("Forward", forward);
            telemetry.addData("Turn", turn);
            telemetry.update();
        }
    }
}
