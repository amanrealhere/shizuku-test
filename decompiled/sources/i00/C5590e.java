package i00;

import android.os.Handler;
import android.os.Looper;
import c10.AbstractC1333b;
import h00.InterfaceC5263v;
import p239jb.C6123a;

/* JADX INFO: renamed from: i00.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5590e {

    /* JADX INFO: renamed from: b */
    public static C5590e f25541b;

    /* JADX INFO: renamed from: a */
    public final Object f25542a;

    public C5590e(InterfaceC5263v interfaceC5263v) {
        this.f25542a = interfaceC5263v;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m13104a(AbstractC1333b abstractC1333b) {
        throw null;
    }

    public C5590e() {
        this.f25542a = new Object();
        new Handler(Looper.getMainLooper(), new C6123a(this));
    }
}
