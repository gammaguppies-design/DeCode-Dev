package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareDevice;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class DriveBaseTestAuto extends DriveBaseAuto {
    @Override
    public void runOpMode() throws InterruptedException {
        for (HardwareDevice hardwareDevice : hardwareMap) {


            driveTo(slow, 30, 60, 90,1);

        }


    }
}
