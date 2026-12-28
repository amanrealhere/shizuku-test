package com.samsung.android.app.smartcapture.smartselect.filelooker;

import android.content.Context;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureConstants;
import java.io.File;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class GifFileLooker extends FileLooker {

    /* JADX INFO: renamed from: a */
    public final Context f15823a;

    /* JADX INFO: renamed from: b */
    public String f15824b;

    /* JADX INFO: renamed from: c */
    public long f15825c;

    /* JADX INFO: renamed from: d */
    public FileSizeUpdateListner f15826d;

    /* JADX INFO: renamed from: e */
    public final Handler f15827e = new Handler() { // from class: com.samsung.android.app.smartcapture.smartselect.filelooker.GifFileLooker.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            GifFileLooker gifFileLooker = GifFileLooker.this;
            Handler handler = gifFileLooker.f15827e;
            File file = new File(gifFileLooker.f15824b);
            if (file.exists()) {
                long length = file.length();
                if (length != gifFileLooker.f15825c) {
                    gifFileLooker.f15825c = length;
                }
            } else {
                Log.m6501a("GifFileLooker", "not exist");
            }
            gifFileLooker.f15826d.mo7639a(gifFileLooker.f15825c);
            handler.removeMessages(1001);
            handler.sendEmptyMessageDelayed(1001, 500);
        }
    };

    public GifFileLooker(Context context) {
        this.f15823a = context;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.filelooker.FileLooker
    /* JADX INFO: renamed from: a */
    public final String mo7653a(String str) {
        Context context;
        if (this.f15824b == null && (context = this.f15823a) != null) {
            File cacheDir = context.getCacheDir();
            if (cacheDir == null) {
                Log.m6502b("GifFileLooker", "Failed to get internal files directory. Cannot create GIF file path.");
            } else {
                this.f15824b = AbstractC10177l0.m19442h(cacheDir.getAbsolutePath() + File.separator + Environment.DIRECTORY_PICTURES, "/", AbstractC0073a.m167s(new StringBuilder(), FileUtils.m6412n(System.currentTimeMillis(), SmartCaptureConstants.f13410b, str), ".gif"));
            }
        }
        return this.f15824b;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.filelooker.FileLooker
    /* JADX INFO: renamed from: b */
    public final void mo7654b() {
        Handler handler = this.f15827e;
        if (handler != null) {
            handler.removeMessages(1001);
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.filelooker.FileLooker
    /* JADX INFO: renamed from: c */
    public final void mo7655c(FileSizeUpdateListner fileSizeUpdateListner) {
        this.f15826d = fileSizeUpdateListner;
        Handler handler = this.f15827e;
        if (handler != null) {
            handler.sendEmptyMessage(1001);
        }
    }
}
