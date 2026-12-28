package com.samsung.android.app.smartcapture.screenrecorder.recorder;

import android.os.HandlerThread;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.WatchService;

/* JADX INFO: loaded from: classes.dex */
public class FileWatchManager {

    /* JADX INFO: renamed from: e */
    public static final WatchService f14217e;

    /* JADX INFO: renamed from: a */
    public final ScreenRecorderContext f14218a;

    /* JADX INFO: renamed from: b */
    public final ScreenRecorder f14219b;

    /* JADX INFO: renamed from: c */
    public HandlerThread f14220c;

    /* JADX INFO: renamed from: d */
    public boolean f14221d = true;

    static {
        try {
            f14217e = FileSystems.getDefault().newWatchService();
        } catch (IOException e2) {
            Log.m7177c("FileWatchManager", "newWatchService()", e2);
        }
    }

    public FileWatchManager(ScreenRecorder screenRecorder, ScreenRecorderContext screenRecorderContext) throws IOException {
        this.f14218a = screenRecorderContext;
        this.f14219b = screenRecorder;
        if (f14217e == null) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7108a() {
        HandlerThread handlerThread = this.f14220c;
        if (handlerThread == null || !handlerThread.isAlive()) {
            return;
        }
        this.f14220c.quitSafely();
    }
}
