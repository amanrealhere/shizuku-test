package com.sec.spac.shaded.google.protobuf;

import java.util.AbstractList;
import java.util.List;
import p509vt.C10806c;
import p616zn.EnumC13154i;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3479n0 extends AbstractList {

    /* JADX INFO: renamed from: a */
    public final List f19252a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3475m0 f19253b;

    public C3479n0(List list, InterfaceC3475m0 interfaceC3475m0) {
        this.f19252a = list;
        this.f19253b = interfaceC3475m0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        EnumC13154i enumC13154i;
        Object obj = this.f19252a.get(i11);
        ((C10806c) this.f19253b).getClass();
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue == 0) {
            enumC13154i = EnumC13154i.KEY_USE_UNSPECIFIED;
        } else if (iIntValue != 1) {
            enumC13154i = iIntValue != 2 ? null : EnumC13154i.KEY_USE_SIGNING;
        } else {
            enumC13154i = EnumC13154i.KEY_USE_ENCAPSULATION;
        }
        return enumC13154i == null ? EnumC13154i.UNRECOGNIZED : enumC13154i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19252a.size();
    }
}
