package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.p4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1938p4 extends AbstractC1902m4 {

    /* JADX INFO: renamed from: c */
    public final C1853i3 f7953c;

    /* JADX INFO: renamed from: d */
    public final String f7954d;

    /* JADX INFO: renamed from: e */
    public final C1890l4 f7955e;

    /* JADX INFO: renamed from: f */
    public final C1914n4[] f7956f;

    public C1938p4(C1853i3 c1853i3, C1890l4 c1890l4) {
        this.f7817a = c1890l4;
        this.f7953c = c1853i3;
        this.f7954d = AbstractC1950q4.m4488a(c1890l4, null, c1853i3.m4125N());
        this.f7955e = c1890l4;
        this.f7956f = new C1914n4[c1853i3.f7649e.size()];
        for (int i11 = 0; i11 < c1853i3.f7649e.size(); i11++) {
            this.f7956f[i11] = new C1914n4((C2008v2) c1853i3.f7649e.get(i11), c1890l4, this);
        }
        c1890l4.f7788M.m584f(this);
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: c */
    public final C1890l4 mo3898c() {
        return this.f7955e;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: d */
    public final String mo3899d() {
        return this.f7954d;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: e */
    public final String mo3900e() {
        return this.f7953c.m4125N();
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: i */
    public final AbstractC1777c mo3901i() {
        return this.f7953c;
    }
}
