package p450t0;

import android.os.Looper;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: t0.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9621b {

    /* JADX INFO: renamed from: a */
    public static final long f39747a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f39748b = 0;

    static {
        long id2;
        AbstractC11248pe.m20529b(C9617a.f39739c);
        try {
            id2 = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id2 = -1;
        }
        f39747a = id2;
    }
}
