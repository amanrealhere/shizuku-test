package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.b9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1775b9 implements InterfaceC1834g8 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 f7461a;

    /* JADX INFO: renamed from: b */
    public final String f7462b;

    /* JADX INFO: renamed from: c */
    public final Object[] f7463c;

    /* JADX INFO: renamed from: d */
    public final int f7464d;

    public C1775b9(AbstractC1940p6 abstractC1940p6, String str, Object[] objArr) {
        this.f7461a = abstractC1940p6;
        this.f7462b = str;
        this.f7463c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f7464d = cCharAt;
            return;
        }
        int i11 = cCharAt & 8191;
        int i12 = 13;
        int i13 = 1;
        while (true) {
            int i14 = i13 + 1;
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 < 55296) {
                this.f7464d = i11 | (cCharAt2 << i12);
                return;
            } else {
                i11 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i13 = i14;
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC1834g8
    /* JADX INFO: renamed from: a */
    public final boolean mo3943a() {
        return (this.f7464d & 2) == 2;
    }

    @Override // com.google.protobuf.InterfaceC1834g8
    /* JADX INFO: renamed from: b */
    public final InterfaceC1870j8 mo3944b() {
        return this.f7461a;
    }

    @Override // com.google.protobuf.InterfaceC1834g8
    /* JADX INFO: renamed from: c */
    public final EnumC2050y8 mo3945c() {
        int i11 = this.f7464d;
        if ((i11 & 1) != 0) {
            return EnumC2050y8.PROTO2;
        }
        return (i11 & 4) == 4 ? EnumC2050y8.EDITIONS : EnumC2050y8.PROTO3;
    }
}
