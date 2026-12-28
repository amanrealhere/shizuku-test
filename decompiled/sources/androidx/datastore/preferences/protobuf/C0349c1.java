package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0349c1 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0340a f1622a;

    /* JADX INFO: renamed from: b */
    public final String f1623b;

    /* JADX INFO: renamed from: c */
    public final Object[] f1624c;

    /* JADX INFO: renamed from: d */
    public final int f1625d;

    public C0349c1(AbstractC0341a0 abstractC0341a0, String str, Object[] objArr) {
        this.f1622a = abstractC0341a0;
        this.f1623b = str;
        this.f1624c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f1625d = cCharAt;
            return;
        }
        int i11 = cCharAt & 8191;
        int i12 = 13;
        int i13 = 1;
        while (true) {
            int i14 = i13 + 1;
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 < 55296) {
                this.f1625d = i11 | (cCharAt2 << i12);
                return;
            } else {
                i11 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i13 = i14;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final EnumC0417z0 m904a() {
        int i11 = this.f1625d;
        if ((i11 & 1) != 0) {
            return EnumC0417z0.PROTO2;
        }
        return (i11 & 4) == 4 ? EnumC0417z0.EDITIONS : EnumC0417z0.PROTO3;
    }
}
