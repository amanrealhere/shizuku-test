package rw;

import a50.AbstractC0117d;
import p511vw.InterfaceC10840q;

/* JADX INFO: renamed from: rw.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9241c extends AbstractC0117d {

    /* JADX INFO: renamed from: c */
    public final InterfaceC10840q[] f38117c;

    /* JADX WARN: Illegal instructions before constructor call */
    public C9241c(int i11, InterfaceC10840q[] interfaceC10840qArr) {
        if (interfaceC10840qArr == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null");
        }
        int i12 = 1;
        int length = interfaceC10840qArr.length - 1;
        if (length != 0) {
            for (int i13 = 31; i13 >= 0; i13--) {
                if (((1 << i13) & length) != 0) {
                    i12 = 1 + i13;
                }
            }
            throw new IllegalStateException("Empty enum: " + interfaceC10840qArr.getClass());
        }
        super(i11, i12);
        this.f38117c = interfaceC10840qArr;
    }

    @Override // a50.AbstractC0117d
    /* JADX INFO: renamed from: d */
    public final Object mo337d(int i11) {
        int i12 = (1 << this.f304b) - 1;
        int i13 = this.f303a;
        int i14 = (i11 & (i12 << i13)) >> i13;
        for (InterfaceC10840q interfaceC10840q : this.f38117c) {
            if (interfaceC10840q.mo17401a() == i14) {
                return interfaceC10840q;
            }
        }
        return null;
    }
}
