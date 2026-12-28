package p522w9;

import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;
import lt.AbstractC6843a;

/* JADX INFO: renamed from: w9.ee */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11040ee {
    /* JADX INFO: renamed from: a */
    public static final void m20370a(AbstractC6843a abstractC6843a, ByteBuffer dst, int i11) throws EOFException {
        AbstractC6405j.m14278f(abstractC6843a, "<this>");
        AbstractC6405j.m14278f(dst, "dst");
        ByteBuffer byteBuffer = abstractC6843a.f29794a;
        int i12 = abstractC6843a.f29795b;
        if (abstractC6843a.f29796c - i12 < i11) {
            throw new EOFException("Not enough bytes to read a buffer content of size " + i11 + '.');
        }
        int iLimit = dst.limit();
        try {
            dst.limit(dst.position() + i11);
            AbstractC11151kc.m20441a(byteBuffer, dst, i12);
            dst.limit(iLimit);
            abstractC6843a.m15022c(i11);
        } catch (Throwable th2) {
            dst.limit(iLimit);
            throw th2;
        }
    }
}
