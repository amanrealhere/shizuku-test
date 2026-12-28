package p048c8;

import java.util.Arrays;
import java.util.List;
import p087d8.AbstractC3957c;
import p498v7.C10703i;
import p498v7.C10718w;
import p543x7.C11631d;
import p543x7.InterfaceC11630c;

/* JADX INFO: renamed from: c8.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1595s implements InterfaceC1578b {

    /* JADX INFO: renamed from: a */
    public final String f6510a;

    /* JADX INFO: renamed from: b */
    public final List f6511b;

    /* JADX INFO: renamed from: c */
    public final boolean f6512c;

    public C1595s(String str, List list, boolean z9) {
        this.f6510a = str;
        this.f6511b = list;
        this.f6512c = z9;
    }

    @Override // p048c8.InterfaceC1578b
    /* JADX INFO: renamed from: a */
    public final InterfaceC11630c mo2694a(C10718w c10718w, C10703i c10703i, AbstractC3957c abstractC3957c) {
        return new C11631d(c10718w, abstractC3957c, this, c10703i);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f6510a + "' Shapes: " + Arrays.toString(this.f6511b.toArray()) + '}';
    }
}
