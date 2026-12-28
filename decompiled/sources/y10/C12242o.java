package y10;

import java.security.cert.CertPathParameters;
import java.security.cert.PKIXParameters;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p192hc.C5395b;

/* JADX INFO: renamed from: y10.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C12242o implements CertPathParameters {

    /* JADX INFO: renamed from: H */
    public final Map f46433H;

    /* JADX INFO: renamed from: L */
    public final boolean f46434L;

    /* JADX INFO: renamed from: M */
    public final Set f46435M;

    /* JADX INFO: renamed from: a */
    public final PKIXParameters f46436a;

    /* JADX INFO: renamed from: b */
    public final C12240m f46437b;

    /* JADX INFO: renamed from: c */
    public final Date f46438c;

    /* JADX INFO: renamed from: d */
    public final Date f46439d;

    /* JADX INFO: renamed from: e */
    public final List f46440e;

    /* JADX INFO: renamed from: f */
    public final Map f46441f;

    /* JADX INFO: renamed from: s */
    public final List f46442s;

    public C12242o(C5395b c5395b) {
        this.f46436a = (PKIXParameters) c5395b.f25016d;
        this.f46438c = (Date) c5395b.f25017e;
        this.f46439d = (Date) c5395b.f25018f;
        this.f46440e = Collections.unmodifiableList(c5395b.f25013a);
        this.f46441f = Collections.unmodifiableMap(new HashMap((HashMap) c5395b.f25020h));
        this.f46442s = Collections.unmodifiableList(c5395b.f25014b);
        this.f46433H = Collections.unmodifiableMap(new HashMap((HashMap) c5395b.f25021i));
        this.f46437b = (C12240m) c5395b.f25019g;
        this.f46434L = c5395b.f25015c;
        this.f46435M = Collections.unmodifiableSet((Set) c5395b.f25022j);
    }

    @Override // java.security.cert.CertPathParameters
    public final Object clone() {
        return this;
    }
}
