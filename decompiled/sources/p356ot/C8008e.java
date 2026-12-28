package p356ot;

import kotlin.jvm.internal.AbstractC6405j;
import lt.C6845c;
import lt.C6846d;
import p522w9.AbstractC11172le;
import p522w9.AbstractC11210ne;
import p566xx.AbstractC12151a;

/* JADX INFO: renamed from: ot.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C8008e extends AbstractC8013j {
    public C8008e(byte[] bArr) {
        super(true, EnumC8019p.CLOSE, bArr, false, false, false);
    }

    public C8008e(C8006c c8006c) {
        C6845c c6845c = new C6845c();
        try {
            AbstractC11172le.m20472a(c6845c, c8006c.f33934a);
            String str = c8006c.f33935b;
            AbstractC11210ne.m20509e(c6845c, str, 0, str.length(), AbstractC12151a.f46090a);
            C6846d packet = c6845c.m15032r();
            AbstractC6405j.m14278f(packet, "packet");
            this(AbstractC11210ne.m20507c(packet));
        } catch (Throwable th2) {
            c6845c.close();
            throw th2;
        }
    }
}
