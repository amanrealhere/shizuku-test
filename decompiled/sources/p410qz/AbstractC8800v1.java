package p410qz;

import java.io.InputStream;

/* JADX INFO: renamed from: qz.v1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8800v1 extends InputStream {

    /* JADX INFO: renamed from: a */
    public final InputStream f36737a;

    /* JADX INFO: renamed from: b */
    public final int f36738b;

    public AbstractC8800v1(InputStream inputStream, int i11) {
        this.f36737a = inputStream;
        this.f36738b = i11;
    }

    /* JADX INFO: renamed from: a */
    public final void m18045a() {
        InputStream inputStream = this.f36737a;
        if (inputStream instanceof C8791s1) {
            C8791s1 c8791s1 = (C8791s1) inputStream;
            c8791s1.f36720f = true;
            c8791s1.m18029d();
        }
    }
}
