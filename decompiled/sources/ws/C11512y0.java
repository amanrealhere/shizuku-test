package ws;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: ws.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11512y0 {
    /* JADX INFO: renamed from: a */
    public static EnumC11514z0 m20729a(int i11) {
        if (768 > i11 || i11 >= 772) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Invalid TLS version code "));
        }
        return EnumC11514z0.byOrdinal[i11 - 768];
    }
}
