package p578y9;

import java.io.Closeable;
import p522w9.AbstractC11229oe;

/* JADX INFO: renamed from: y9.gd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12417gd {
    /* JADX INFO: renamed from: a */
    public static final void m21935a(Closeable closeable, Throwable th2) {
        if (closeable != null) {
            if (th2 == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th3) {
                AbstractC11229oe.m20518a(th2, th3);
            }
        }
    }
}
