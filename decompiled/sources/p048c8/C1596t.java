package p048c8;

import p004a3.AbstractC0073a;
import p031b8.C1078a;
import p087d8.AbstractC3957c;
import p498v7.C10703i;
import p498v7.C10718w;
import p543x7.C11647t;
import p543x7.InterfaceC11630c;

/* JADX INFO: renamed from: c8.t */
/* JADX INFO: loaded from: classes.dex */
public final class C1596t implements InterfaceC1578b {

    /* JADX INFO: renamed from: a */
    public final String f6513a;

    /* JADX INFO: renamed from: b */
    public final int f6514b;

    /* JADX INFO: renamed from: c */
    public final C1078a f6515c;

    /* JADX INFO: renamed from: d */
    public final boolean f6516d;

    public C1596t(String str, int i11, C1078a c1078a, boolean z9) {
        this.f6513a = str;
        this.f6514b = i11;
        this.f6515c = c1078a;
        this.f6516d = z9;
    }

    @Override // p048c8.InterfaceC1578b
    /* JADX INFO: renamed from: a */
    public final InterfaceC11630c mo2694a(C10718w c10718w, C10703i c10703i, AbstractC3957c abstractC3957c) {
        return new C11647t(c10718w, abstractC3957c, this);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShapePath{name=");
        sb2.append(this.f6513a);
        sb2.append(", index=");
        return AbstractC0073a.m166r(sb2, this.f6514b, '}');
    }
}
