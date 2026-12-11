package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class ColourSensor {
    private RevColorSensorV3 sensor;
    public double B;
    public double G;
    public double R;
    public double distance;
    public String result;

    ColourSensor(HardwareMap hardwareMap, String name){
        sensor = hardwareMap.get(RevColorSensorV3.class, name);
    }

    public void update() {
        B = sensor.blue();
        G = sensor.green();
        R = sensor.red();
        distance = sensor.getDistance(DistanceUnit.CM);


        if(distance < 5) {
            if (G / 2 > B) {
                result = "P";
            } else {
                if (B > R) {
                    result = "B";
                }
            }
        } else {
            result= "none";
        }

    }
}
