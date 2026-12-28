package com.samsung.android.app.smartcapture.screenshot;

import android.content.Context;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.baseutil.log.Assert;

/* JADX INFO: loaded from: classes.dex */
public class ToastManager {

    /* JADX INFO: renamed from: a */
    public final Context f14845a;

    /* JADX INFO: renamed from: b */
    public Toast f14846b;

    public ToastManager(Context context) {
        Assert.m6495c(context);
        this.f14845a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m7352a(int i11, String str) {
        Toast toast = this.f14846b;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(this.f14845a, str, 0);
        toastMakeText.setGravity(81, 0, i11);
        toastMakeText.show();
        this.f14846b = toastMakeText;
    }
}
