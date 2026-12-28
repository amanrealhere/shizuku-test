package com.samsung.android.app.smartcapture.screenrecorder.recorder;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.screenrecorder.util.FileSystemUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import mh.RunnableC7272e;

/* JADX INFO: loaded from: classes.dex */
public class StorageChecker extends Handler {

    /* JADX INFO: renamed from: a */
    public final ScreenRecorderContext f14264a;

    /* JADX INFO: renamed from: b */
    public final ScreenRecorder f14265b;

    /* JADX INFO: renamed from: d */
    public int f14267d = 1000;

    /* JADX INFO: renamed from: c */
    public boolean f14266c = true;

    public StorageChecker(ScreenRecorder screenRecorder, ScreenRecorderContext screenRecorderContext) {
        this.f14264a = screenRecorderContext;
        this.f14265b = screenRecorder;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        boolean z9;
        if (message.what == 1) {
            long jM7174a = FileSystemUtil.m7174a();
            Log.m7178d("StorageChecker", "free space check : " + jM7174a + " MB");
            ScreenRecorderContext screenRecorderContext = this.f14264a;
            if (jM7174a < screenRecorderContext.f14255j) {
                Log.m7178d("StorageChecker", "free space check < dutyFreeSpaceMB : " + jM7174a);
                if (this.f14265b.m7113d()) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC7272e(12, this));
                }
                z9 = false;
            } else {
                long jM6410l = FileUtils.m6410l(screenRecorderContext.f14247b, screenRecorderContext.f14250e);
                if (jM6410l > 1048576) {
                    Log.m7178d("StorageChecker", "file size check : " + (jM6410l / 1048576) + " MB");
                } else if (jM6410l > 1024) {
                    Log.m7178d("StorageChecker", "file size check : " + (jM6410l / 1024) + " KB");
                } else {
                    Log.m7178d("StorageChecker", "file size check : " + jM6410l + " B");
                }
                z9 = true;
            }
            if (this.f14266c && z9) {
                sendEmptyMessageDelayed(1, this.f14267d);
            }
        }
    }
}
