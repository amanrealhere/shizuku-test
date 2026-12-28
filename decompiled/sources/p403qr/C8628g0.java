package p403qr;

import java.util.concurrent.atomic.AtomicLong;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8628g0 {

    /* JADX INFO: renamed from: d */
    public static final AtomicLong f36362d = new AtomicLong();

    /* JADX INFO: renamed from: a */
    public final String f36363a;

    /* JADX INFO: renamed from: b */
    public final String f36364b;

    /* JADX INFO: renamed from: c */
    public final long f36365c;

    public C8628g0(String str, String str2, long j11) {
        AbstractC12580pf.m22112i(str, "typeName");
        AbstractC12580pf.m22108e(!str.isEmpty(), "empty type");
        this.f36363a = str;
        this.f36364b = str2;
        this.f36365c = j11;
    }

    /* JADX INFO: renamed from: a */
    public static C8628g0 m17747a(String str, Class cls) {
        String simpleName = cls.getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return new C8628g0(simpleName, str, f36362d.incrementAndGet());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f36363a + "<" + this.f36365c + ">");
        String str = this.f36364b;
        if (str != null) {
            sb2.append(": (");
            sb2.append(str);
            sb2.append(')');
        }
        return sb2.toString();
    }
}
