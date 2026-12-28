package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.b4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1770b4 extends AbstractC1902m4 {

    /* JADX INFO: renamed from: c */
    public final String f7444c;

    /* JADX INFO: renamed from: d */
    public final String f7445d;

    /* JADX INFO: renamed from: e */
    public final C1890l4 f7446e;

    public C1770b4(String str, String str2, C1890l4 c1890l4) {
        this.f7446e = c1890l4;
        this.f7445d = str2;
        this.f7444c = str;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: c */
    public final C1890l4 mo3898c() {
        return this.f7446e;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: d */
    public final String mo3899d() {
        return this.f7445d;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: e */
    public final String mo3900e() {
        return this.f7444c;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: i */
    public final AbstractC1777c mo3901i() {
        return this.f7446e.f7789c;
    }
}
