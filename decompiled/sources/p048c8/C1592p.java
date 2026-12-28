package p048c8;

import p031b8.C1079b;
import p031b8.InterfaceC1083f;
import p087d8.AbstractC3957c;
import p498v7.C10703i;
import p498v7.C10718w;
import p543x7.C11646s;
import p543x7.InterfaceC11630c;

/* JADX INFO: renamed from: c8.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1592p implements InterfaceC1578b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1083f f6500a;

    public C1592p(String str, C1079b c1079b) {
        this.f6500a = c1079b;
    }

    @Override // p048c8.InterfaceC1578b
    /* JADX INFO: renamed from: a */
    public final InterfaceC11630c mo2694a(C10718w c10718w, C10703i c10703i, AbstractC3957c abstractC3957c) {
        return new C11646s(c10718w, abstractC3957c, this);
    }
}
