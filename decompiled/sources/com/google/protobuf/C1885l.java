package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1885l extends C1897m {

    /* JADX INFO: renamed from: e */
    public final int f7751e;

    /* JADX INFO: renamed from: f */
    public final int f7752f;

    public C1885l(int i11, int i12, byte[] bArr) {
        super(bArr);
        ByteString.m3831k(i11, i11 + i12, bArr.length);
        this.f7751e = i11;
        this.f7752f = i12;
    }

    @Override // com.google.protobuf.C1897m
    /* JADX INFO: renamed from: H */
    public final int mo4240H() {
        return this.f7751e;
    }

    @Override // com.google.protobuf.C1897m, com.google.protobuf.ByteString
    /* JADX INFO: renamed from: h */
    public final byte mo3840h(int i11) {
        ByteString.m3830j(i11, this.f7752f);
        return this.f7812d[this.f7751e + i11];
    }

    @Override // com.google.protobuf.C1897m, com.google.protobuf.ByteString
    /* JADX INFO: renamed from: q */
    public final void mo3841q(byte[] bArr, int i11, int i12, int i13) {
        System.arraycopy(this.f7812d, this.f7751e + i11, bArr, i12, i13);
    }

    @Override // com.google.protobuf.C1897m, com.google.protobuf.ByteString
    /* JADX INFO: renamed from: s */
    public final byte mo3843s(int i11) {
        return this.f7812d[this.f7751e + i11];
    }

    @Override // com.google.protobuf.C1897m, com.google.protobuf.ByteString
    public final int size() {
        return this.f7752f;
    }
}
