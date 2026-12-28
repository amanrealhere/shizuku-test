package com.samsung.android.app.smartcapture.screenshot;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder;
import com.samsung.android.app.smartcapture.baseutil.image.FileSaveTask;
import com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager;
import com.samsung.android.app.smartcapture.baseutil.log.Assert;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.GlobalScreenshotFileManager;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import tj.C9800e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/GlobalScreenshotTask;", "Lcom/samsung/android/app/smartcapture/baseutil/image/FileSaveTask;", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GlobalScreenshotTask extends FileSaveTask {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f14698l = 0;

    /* JADX INFO: renamed from: g */
    public final long f14699g;

    /* JADX INFO: renamed from: h */
    public final String f14700h;

    /* JADX INFO: renamed from: i */
    public final String f14701i;

    /* JADX INFO: renamed from: j */
    public final GlobalScreenshotFileManager f14702j;

    /* JADX INFO: renamed from: k */
    public final C9800e f14703k;

    public GlobalScreenshotTask(Context context, String str, long j11) {
        super(str, null, null);
        this.f14699g = j11;
        this.f14700h = str;
        this.f14701i = "GlobalScreenshotTask";
        C9800e c9800e = new C9800e(0, this);
        this.f14703k = c9800e;
        Assert.m6494b(null, j11 != -1);
        GlobalScreenshotFileManager globalScreenshotFileManagerM6606d = GlobalScreenshotFileManager.m6606d(context);
        AbstractC6405j.m14277e(globalScreenshotFileManagerM6606d, "getInstance(...)");
        this.f14702j = globalScreenshotFileManagerM6606d;
        globalScreenshotFileManagerM6606d.m6610e(c9800e);
        GlobalScreenshotFileManager.ScreenshotFileState screenshotFileStateM6608b = globalScreenshotFileManagerM6606d.m6608b(j11);
        if (screenshotFileStateM6608b != null) {
            this.f13131d = screenshotFileStateM6608b.f13369e ? 2 : 1;
            return;
        }
        Log.m6502b("GlobalScreenshotTask", "GlobalScreenshotTask : Cannot find state info! TID=" + j11);
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.image.FileSaveTask
    /* JADX INFO: renamed from: a */
    public final void mo6458a(Context context) {
        GlobalScreenshotFileManager globalScreenshotFileManager = this.f14702j;
        long j11 = this.f14699g;
        GlobalScreenshotFileManager.ScreenshotFileState screenshotFileStateM6608b = globalScreenshotFileManager.m6608b(j11);
        if (screenshotFileStateM6608b == null) {
            Log.m6502b(this.f14701i, "deleteFile : Could not find file state! TrID=" + j11);
            return;
        }
        if (screenshotFileStateM6608b.f13369e) {
            globalScreenshotFileManager.m6607a(context, j11);
        } else {
            screenshotFileStateM6608b.f13367c = true;
            globalScreenshotFileManager.m6613h(screenshotFileStateM6608b);
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.image.FileSaveTask
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF14700h() {
        return this.f14700h;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.image.FileSaveTask
    /* JADX INFO: renamed from: c */
    public final void mo6460c() {
        this.f14702j.m6612g(this.f14703k);
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.image.FileSaveTask
    /* JADX INFO: renamed from: d */
    public final void mo6461d(Context context, ImageFileManager.PrepareListener prepareListener) {
        if (this.f13131d == 2) {
            prepareListener.mo388g(new BitmapEncoder.Result(), this.f14700h, this.f13129b);
        } else {
            this.f13132e = prepareListener;
        }
    }
}
