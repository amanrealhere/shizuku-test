package p355os;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: os.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7983g0 {

    /* JADX INFO: renamed from: a */
    public final C7977d0 f33874a;

    /* JADX INFO: renamed from: b */
    public final String f33875b;

    /* JADX INFO: renamed from: c */
    public final int f33876c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f33877d;

    /* JADX INFO: renamed from: e */
    public final String f33878e;

    /* JADX INFO: renamed from: f */
    public final String f33879f;

    /* JADX INFO: renamed from: g */
    public final boolean f33880g;

    /* JADX INFO: renamed from: h */
    public final String f33881h;

    /* JADX INFO: renamed from: i */
    public final C6866o f33882i;

    /* JADX INFO: renamed from: j */
    public final C6866o f33883j;

    /* JADX INFO: renamed from: k */
    public final C6866o f33884k;

    /* JADX INFO: renamed from: l */
    public final C6866o f33885l;

    /* JADX INFO: renamed from: m */
    public final C6866o f33886m;

    public C7983g0(C7977d0 protocol, String host, int i11, ArrayList arrayList, InterfaceC8001y parameters, String fragment, String str, String str2, boolean z9, String str3) {
        AbstractC6405j.m14278f(protocol, "protocol");
        AbstractC6405j.m14278f(host, "host");
        AbstractC6405j.m14278f(parameters, "parameters");
        AbstractC6405j.m14278f(fragment, "fragment");
        this.f33874a = protocol;
        this.f33875b = host;
        this.f33876c = i11;
        this.f33877d = arrayList;
        this.f33878e = str;
        this.f33879f = str2;
        this.f33880g = z9;
        this.f33881h = str3;
        if ((i11 < 0 || i11 >= 65536) && i11 != 0) {
            throw new IllegalArgumentException("port must be between 0 and 65535, or 0 if not set");
        }
        this.f33882i = AbstractC11248pe.m20529b(new C7981f0(this, 2));
        this.f33883j = AbstractC11248pe.m20529b(new C7981f0(this, 4));
        AbstractC11248pe.m20529b(new C7981f0(this, 3));
        this.f33884k = AbstractC11248pe.m20529b(new C7981f0(this, 5));
        this.f33885l = AbstractC11248pe.m20529b(new C7981f0(this, 1));
        this.f33886m = AbstractC11248pe.m20529b(new C7981f0(this, 0));
    }

    /* JADX INFO: renamed from: a */
    public final int m17052a() {
        int i11 = this.f33876c;
        Integer numValueOf = Integer.valueOf(i11);
        if (i11 == 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : this.f33874a.f33866b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C7983g0.class == obj.getClass() && AbstractC6405j.m14274b(this.f33881h, ((C7983g0) obj).f33881h);
    }

    public final int hashCode() {
        return this.f33881h.hashCode();
    }

    public final String toString() {
        return this.f33881h;
    }
}
