package com.example.custom;

import com.unity3d.player.UnityPlayerActivity;
import android.os.Build;
import android.os.Bundle;

public class CustomUnityActivity extends UnityPlayerActivity {

    private static boolean isPixel10Family() {
        // 例: 「Pixel 10」「Pixel 10 Pro」「Pixel 10 Fold」などをゆるくカバー
        return "Google".equalsIgnoreCase(Build.MANUFACTURER)
                && Build.MODEL != null
                && Build.MODEL.startsWith("Pixel 10");
    }

    private static String appendArg(String cmdLine, String arg) {
        if (arg == null || arg.isEmpty()) return cmdLine;
        if (cmdLine == null || cmdLine.isEmpty()) return arg;
        return cmdLine + " " + arg;
    }

    @Override
    protected String updateUnityCommandLineArguments(String cmdLine) {
        // 必要に応じて条件分岐を追加
        if (isPixel10Family()) {
            cmdLine = appendArg(cmdLine, "-force-vulkan");
        }
        // 他にも条件で付けたい引数があればここで appendする
        // 例) 例えば低スペック端末でjobworker-affinityをlitteleに指定する等
        // cmdLine = appendArg(cmdLine, "-platform-android-jobworker-affinity little");

        return cmdLine;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
}
