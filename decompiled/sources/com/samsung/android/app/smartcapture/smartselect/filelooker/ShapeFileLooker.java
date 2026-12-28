package com.samsung.android.app.smartcapture.smartselect.filelooker;

import android.content.Context;
import android.os.Environment;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureConstants;
import java.io.File;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class ShapeFileLooker extends FileLooker {

    /* JADX INFO: renamed from: a */
    public Context f15831a;

    /* JADX INFO: renamed from: b */
    public String f15832b;

    @Override // com.samsung.android.app.smartcapture.smartselect.filelooker.FileLooker
    /* JADX INFO: renamed from: a */
    public final String mo7653a(String str) {
        Context context = this.f15831a;
        if (this.f15832b == null && context != null) {
            this.f15832b = AbstractC10177l0.m19442h(context.getFilesDir().getAbsolutePath() + File.separator + Environment.DIRECTORY_PICTURES, "/", AbstractC0073a.m167s(new StringBuilder(), FileUtils.m6412n(System.currentTimeMillis(), SmartCaptureConstants.f13410b, str), ".png"));
        }
        return this.f15832b;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.filelooker.FileLooker
    /* JADX INFO: renamed from: b */
    public final void mo7654b() {
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.filelooker.FileLooker
    /* JADX INFO: renamed from: c */
    public final void mo7655c(FileSizeUpdateListner fileSizeUpdateListner) {
    }
}
