package p340o9;

import android.content.Context;
import p336o4.C7804k;

/* JADX INFO: renamed from: o9.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7836b {

    /* JADX INFO: renamed from: b */
    public static final C7836b f32656b;

    /* JADX INFO: renamed from: a */
    public C7804k f32657a;

    static {
        C7836b c7836b = new C7836b();
        c7836b.f32657a = null;
        f32656b = c7836b;
    }

    /* JADX INFO: renamed from: a */
    public static C7804k m16567a(Context context) {
        C7804k c7804k;
        C7836b c7836b = f32656b;
        synchronized (c7836b) {
            try {
                if (c7836b.f32657a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    c7836b.f32657a = new C7804k(context, 1);
                }
                c7804k = c7836b.f32657a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c7804k;
    }
}
