package com.samsung.android.app.smartcapture.smartselect.filelooker;

import android.content.Context;
import java.io.File;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class PinFileLooker extends FileLooker {

    /* JADX INFO: renamed from: a */
    public Context f15829a;

    /* JADX INFO: renamed from: b */
    public String f15830b;

    @Override // com.samsung.android.app.smartcapture.smartselect.filelooker.FileLooker
    /* JADX INFO: renamed from: a */
    public final String mo7653a(String str) {
        Context context = this.f15829a;
        if (this.f15830b == null && context != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(context.getFilesDir().getAbsolutePath());
            this.f15830b = AbstractC10177l0.m19441g(AbstractC0073a.m167s(sb2, File.separator, "Pin"), "/SmartSelect_Pin.jpg");
        }
        return this.f15830b;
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
