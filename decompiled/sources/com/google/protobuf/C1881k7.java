package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.k7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1881k7 {

    /* JADX INFO: renamed from: a */
    public ByteString f7741a;

    /* JADX INFO: renamed from: b */
    public final C1795d5 f7742b;

    /* JADX INFO: renamed from: c */
    public volatile InterfaceC1870j8 f7743c;

    /* JADX INFO: renamed from: d */
    public volatile ByteString f7744d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1870j8 f7745e;

    public C1881k7(InterfaceC1870j8 interfaceC1870j8, C1795d5 c1795d5, ByteString byteString) {
        if (c1795d5 == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if (byteString == null) {
            throw new NullPointerException("found null ByteString");
        }
        this.f7742b = c1795d5;
        this.f7741a = byteString;
        this.f7745e = interfaceC1870j8;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 m4228a() {
        InterfaceC1870j8 interfaceC1870j8 = this.f7745e;
        if (this.f7743c == null) {
            synchronized (this) {
                if (this.f7743c == null) {
                    try {
                        if (this.f7741a != null) {
                            this.f7743c = interfaceC1870j8.mo3887v().mo3895a(this.f7741a, this.f7742b);
                            this.f7744d = this.f7741a;
                        } else {
                            this.f7743c = interfaceC1870j8;
                            this.f7744d = ByteString.f7388b;
                        }
                    } catch (C1760a7 unused) {
                        this.f7743c = interfaceC1870j8;
                        this.f7744d = ByteString.f7388b;
                    }
                }
            }
        }
        return this.f7743c;
    }

    /* JADX INFO: renamed from: b */
    public final ByteString m4229b() {
        if (this.f7744d != null) {
            return this.f7744d;
        }
        ByteString byteString = this.f7741a;
        if (byteString != null) {
            return byteString;
        }
        synchronized (this) {
            try {
                if (this.f7744d != null) {
                    return this.f7744d;
                }
                if (this.f7743c == null) {
                    this.f7744d = ByteString.f7388b;
                } else {
                    this.f7744d = this.f7743c.mo3949i();
                }
                return this.f7744d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean equals(Object obj) {
        return m4228a().equals(obj);
    }

    public final int hashCode() {
        return m4228a().hashCode();
    }

    public final String toString() {
        return m4228a().toString();
    }
}
