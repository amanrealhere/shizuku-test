package p081d2;

import java.util.ArrayList;
import java.util.List;
import p042c2.InterfaceC1467s1;
import p208i2.C5610g;

/* JADX INFO: renamed from: d2.s1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3796s1 implements InterfaceC1467s1 {

    /* JADX INFO: renamed from: a */
    public final int f20254a;

    /* JADX INFO: renamed from: b */
    public final List f20255b;

    /* JADX INFO: renamed from: c */
    public Float f20256c = null;

    /* JADX INFO: renamed from: d */
    public Float f20257d = null;

    /* JADX INFO: renamed from: e */
    public C5610g f20258e = null;

    /* JADX INFO: renamed from: f */
    public C5610g f20259f = null;

    public C3796s1(int i11, ArrayList arrayList) {
        this.f20254a = i11;
        this.f20255b = arrayList;
    }

    @Override // p042c2.InterfaceC1467s1
    /* JADX INFO: renamed from: l */
    public final boolean mo3096l() {
        return this.f20255b.contains(this);
    }
}
