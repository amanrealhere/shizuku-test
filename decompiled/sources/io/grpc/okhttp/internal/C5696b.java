package io.grpc.okhttp.internal;

/* JADX INFO: renamed from: io.grpc.okhttp.internal.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5696b {

    /* JADX INFO: renamed from: a */
    public final boolean f25852a;

    /* JADX INFO: renamed from: b */
    public String[] f25853b;

    /* JADX INFO: renamed from: c */
    public String[] f25854c;

    /* JADX INFO: renamed from: d */
    public boolean f25855d;

    public C5696b(boolean z9) {
        this.f25852a = z9;
    }

    /* JADX INFO: renamed from: a */
    public final C5697c m13236a() {
        return new C5697c(this);
    }

    /* JADX INFO: renamed from: b */
    public final void m13237b(EnumC5695a... enumC5695aArr) {
        if (!this.f25852a) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }
        String[] strArr = new String[enumC5695aArr.length];
        for (int i11 = 0; i11 < enumC5695aArr.length; i11++) {
            strArr[i11] = enumC5695aArr[i11].javaName;
        }
        this.f25853b = strArr;
    }

    /* JADX INFO: renamed from: c */
    public final void m13238c() {
        if (!this.f25852a) {
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        this.f25855d = true;
    }

    /* JADX INFO: renamed from: d */
    public final void m13239d(EnumC5707m... enumC5707mArr) {
        if (!this.f25852a) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        if (enumC5707mArr.length == 0) {
            throw new IllegalArgumentException("At least one TlsVersion is required");
        }
        String[] strArr = new String[enumC5707mArr.length];
        for (int i11 = 0; i11 < enumC5707mArr.length; i11++) {
            strArr[i11] = enumC5707mArr[i11].javaName;
        }
        this.f25854c = strArr;
    }

    public C5696b(C5697c c5697c) {
        this.f25852a = c5697c.f25857a;
        this.f25853b = c5697c.f25858b;
        this.f25854c = c5697c.f25859c;
        this.f25855d = c5697c.f25860d;
    }
}
