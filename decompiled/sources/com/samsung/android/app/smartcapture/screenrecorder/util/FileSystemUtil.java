package com.samsung.android.app.smartcapture.screenrecorder.util;

import android.os.Environment;
import android.os.StatFs;

/* JADX INFO: loaded from: classes.dex */
public abstract class FileSystemUtil {
    /* JADX INFO: renamed from: a */
    public static long m7174a() {
        long availableBytes;
        try {
            availableBytes = new StatFs(Environment.getExternalStorageDirectory().getPath()).getAvailableBytes();
        } catch (Exception e2) {
            Log.m7176b("FileSystemUtil", e2.getMessage());
            availableBytes = 0;
        }
        Log.m7178d("FileSystemUtil", "getAvailableBytes : " + availableBytes);
        return availableBytes / 1048576;
    }
}
