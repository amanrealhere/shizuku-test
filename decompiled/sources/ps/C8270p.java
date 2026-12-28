package ps;

import java.io.Closeable;
import kotlin.jvm.internal.AbstractC6405j;
import p404qs.C8691e;

/* JADX INFO: renamed from: ps.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C8270p implements Closeable {

    /* JADX INFO: renamed from: a */
    public final C8263i f34838a;

    /* JADX INFO: renamed from: b */
    public final C8691e f34839b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f34840c;

    /* JADX INFO: renamed from: d */
    public final int f34841d;

    /* JADX INFO: renamed from: e */
    public final CharSequence f34842e;

    public C8270p(CharSequence version, int i11, CharSequence statusText, C8263i c8263i, C8691e builder) {
        AbstractC6405j.m14278f(version, "version");
        AbstractC6405j.m14278f(statusText, "statusText");
        AbstractC6405j.m14278f(builder, "builder");
        this.f34838a = c8263i;
        this.f34839b = builder;
        this.f34840c = version;
        this.f34841d = i11;
        this.f34842e = statusText;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f34839b.m17853e();
        this.f34838a.m17359d();
    }
}
