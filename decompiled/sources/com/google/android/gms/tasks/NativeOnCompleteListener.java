package com.google.android.gms.tasks;

import ca.C1615m;
import ca.InterfaceC1605c;

/* JADX INFO: loaded from: classes.dex */
public class NativeOnCompleteListener implements InterfaceC1605c {
    @Override // ca.InterfaceC1605c
    /* JADX INFO: renamed from: a */
    public final void mo267a(C1615m c1615m) {
        Object objM3459d;
        String message;
        Exception excM3458c;
        if (c1615m.m3461f()) {
            objM3459d = c1615m.m3459d();
            message = null;
        } else if (c1615m.f6548d || (excM3458c = c1615m.m3458c()) == null) {
            objM3459d = null;
            message = null;
        } else {
            message = excM3458c.getMessage();
            objM3459d = null;
        }
        nativeOnComplete(0L, objM3459d, c1615m.m3461f(), c1615m.f6548d, message);
    }

    public native void nativeOnComplete(long j11, Object obj, boolean z9, boolean z11, String str);
}
