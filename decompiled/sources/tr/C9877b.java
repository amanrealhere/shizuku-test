package tr;

import md.C7247b;
import p227iz.C5909j;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: tr.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9877b {

    /* JADX INFO: renamed from: d */
    public static final C5909j f40502d;

    /* JADX INFO: renamed from: e */
    public static final C5909j f40503e;

    /* JADX INFO: renamed from: f */
    public static final C5909j f40504f;

    /* JADX INFO: renamed from: g */
    public static final C5909j f40505g;

    /* JADX INFO: renamed from: h */
    public static final C5909j f40506h;

    /* JADX INFO: renamed from: a */
    public final C5909j f40507a;

    /* JADX INFO: renamed from: b */
    public final C5909j f40508b;

    /* JADX INFO: renamed from: c */
    public final int f40509c;

    static {
        C5909j c5909j = C5909j.f26513d;
        f40502d = C7247b.m15586B(":status");
        f40503e = C7247b.m15586B(":method");
        f40504f = C7247b.m15586B(":path");
        f40505g = C7247b.m15586B(":scheme");
        f40506h = C7247b.m15586B(":authority");
        C7247b.m15586B(":host");
        C7247b.m15586B(":version");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9877b(C5909j c5909j, String str) {
        this(c5909j, C7247b.m15586B(str));
        C5909j c5909j2 = C5909j.f26513d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9877b) {
            C9877b c9877b = (C9877b) obj;
            if (this.f40507a.equals(c9877b.f40507a) && this.f40508b.equals(c9877b.f40508b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f40508b.hashCode() + ((this.f40507a.hashCode() + 527) * 31);
    }

    public final String toString() {
        return AbstractC10177l0.m19442h(this.f40507a.m13554l(), ": ", this.f40508b.m13554l());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9877b(String str, String str2) {
        this(C7247b.m15586B(str), C7247b.m15586B(str2));
        C5909j c5909j = C5909j.f26513d;
    }

    public C9877b(C5909j c5909j, C5909j c5909j2) {
        this.f40507a = c5909j;
        this.f40508b = c5909j2;
        this.f40509c = c5909j2.mo13546c() + c5909j.mo13546c() + 32;
    }
}
