package org.firstinspires.ftc.teamcode;
import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@Autonomous(name="AutoCodeMaybe?", group="StarterBot")
public class ThingIMadeCuzIWantedToMakeItFromScratch extends OpMode {

    final double Launcher_Time= 1;
    // this is how long the servo should run when the launcher is requested to shoot
    final double LAUNCHER_TARGET_VELOCITY= 1250;
    final double LAUNCHER_MIN_VELOCITY= 1200;
    final double driveSpeed=0.5;
    final double rotationSpeed=0.2;
    final double wheeldiameter=0;
    //ENTER WHEELDIAMETER ONCE YOU GET ITTTTT
    final double encoder_ticks=537.7;
    final double tickerPerMM= (encoder_ticks/(wheeldiameter*Math.PI));
    final double trackWidth=0;
    //FILL THAT IN WITH THE DISTANCE BETWEEN THE THE CENTER OF THE DRIVE WHEELS ON EITHER SIDE OF THE ROBOT

    @Override
    public void init() {

    }

    @Override
    public void loop() {

    }
}
