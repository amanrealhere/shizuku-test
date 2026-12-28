package p048c8;

import p031b8.C1078a;
import p031b8.InterfaceC1083f;
import p087d8.AbstractC3957c;
import p498v7.C10703i;
import p498v7.C10718w;
import p543x7.C11633f;
import p543x7.InterfaceC11630c;

/* JADX INFO: renamed from: c8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1577a implements InterfaceC1578b {

    /* JADX INFO: renamed from: a */
    public final String f6448a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1083f f6449b;

    /* JADX INFO: renamed from: c */
    public final C1078a f6450c;

    /* JADX INFO: renamed from: d */
    public final boolean f6451d;

    /* JADX INFO: renamed from: e */
    public final boolean f6452e;

    public C1577a(String str, InterfaceC1083f interfaceC1083f, C1078a c1078a, boolean z9, boolean z11) {
        this.f6448a = str;
        this.f6449b = interfaceC1083f;
        this.f6450c = c1078a;
        this.f6451d = z9;
        this.f6452e = z11;
    }

    @Override // p048c8.InterfaceC1578b
    /* JADX INFO: renamed from: a */
    public final InterfaceC11630c mo2694a(C10718w c10718w, C10703i c10703i, AbstractC3957c abstractC3957c) {
        return new C11633f(c10718w, abstractC3957c, this);
    }
}
