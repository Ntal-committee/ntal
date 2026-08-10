package net.ntal.ntal.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;

public class ClientKeyStates {
    public static boolean FORWARD;
    public static boolean BACKWARD;
    public static boolean LEFT;
    public static boolean RIGHT;
    public static boolean JUMP;
    public static boolean CTRL;

    public static void update() {
        Minecraft minecraft = Minecraft.getInstance();
        Options options = minecraft.options;

        FORWARD = options.keyUp.isDown();
        BACKWARD = options.keyDown.isDown();
        LEFT = options.keyLeft.isDown();
        RIGHT = options.keyRight.isDown();
        JUMP = options.keyJump.isDown();
        CTRL = options.keyShift.isDown();
    }
}