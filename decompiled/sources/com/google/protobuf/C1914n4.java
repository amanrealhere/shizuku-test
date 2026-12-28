package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.n4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1914n4 extends AbstractC1902m4 {

    /* JADX INFO: renamed from: c */
    public final C2008v2 f7861c;

    /* JADX INFO: renamed from: d */
    public final String f7862d;

    /* JADX INFO: renamed from: e */
    public final C1890l4 f7863e;

    public C1914n4(C2008v2 c2008v2, C1890l4 c1890l4, C1938p4 c1938p4) {
        this.f7817a = c1938p4;
        this.f7861c = c2008v2;
        this.f7863e = c1890l4;
        this.f7862d = c1938p4.f7954d + '.' + c2008v2.m4698O();
        c1890l4.f7788M.m584f(this);
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: c */
    public final C1890l4 mo3898c() {
        return this.f7863e;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: d */
    public final String mo3899d() {
        return this.f7862d;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: e */
    public final String mo3900e() {
        return this.f7861c.m4698O();
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: i */
    public final AbstractC1777c mo3901i() {
        return this.f7861c;
    }
}
