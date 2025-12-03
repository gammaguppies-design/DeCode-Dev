package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareDevice;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.xdrive.XDrive;
import org.firstinspires.ftc.teamcode.xdrive.XDriveAuto;
@Autonomous
public class DriveBaseTestAuto extends XDriveAuto {
    public void runOpMode() throws InterruptedException {
        for (HardwareDevice hardwareDevice : hardwareMap) {

            bot.setpose(48, 60, -90);

            driveTo(slow, -20, 40, 90,1);
            turnTo(90,10,5,1);

        }


    }
}
