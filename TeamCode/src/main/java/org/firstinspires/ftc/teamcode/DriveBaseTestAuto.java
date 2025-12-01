package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareDevice;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.xdrive.XDrive;
import org.firstinspires.ftc.teamcode.xdrive.XDriveAuto;

public class DriveBaseTestAuto extends XDriveAuto {
    @Override
    public void runOpMode() throws InterruptedException {
        for (HardwareDevice hardwareDevice : hardwareMap) {

            bot.setPose(0, 0, 0);

            driveTo(slow, 30, 60, 90,1);
            turnTo(90,10,5,1);

        }


    }
}
