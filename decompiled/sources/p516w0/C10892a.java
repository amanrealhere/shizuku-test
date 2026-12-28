package p516w0;

import java.util.List;
import mu.AbstractC7318e;
import p000a.AbstractC0000a;
import p538x0.AbstractC11583b;

/* JADX INFO: renamed from: w0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10892a extends AbstractC7318e {

    /* JADX INFO: renamed from: a */
    public final AbstractC11583b f43428a;

    /* JADX INFO: renamed from: b */
    public final int f43429b;

    /* JADX INFO: renamed from: c */
    public final int f43430c;

    public C10892a(AbstractC11583b abstractC11583b, int i11, int i12) {
        this.f43428a = abstractC11583b;
        this.f43429b = i11;
        AbstractC0000a.m2c(i11, i12, abstractC11583b.mo13558e());
        this.f43430c = i12 - i11;
    }

    @Override // mu.AbstractC7310a
    /* JADX INFO: renamed from: e */
    public final int mo13558e() {
        return this.f43430c;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC0000a.m0a(i11, this.f43430c);
        return this.f43428a.get(this.f43429b + i11);
    }

    @Override // mu.AbstractC7318e, java.util.List
    public final List subList(int i11, int i12) {
        AbstractC0000a.m2c(i11, i12, this.f43430c);
        int i13 = this.f43429b;
        return new C10892a(this.f43428a, i11 + i13, i13 + i12);
    }
}
