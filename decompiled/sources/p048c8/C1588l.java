package p048c8;

import p087d8.AbstractC3957c;
import p188h8.AbstractC5359b;
import p498v7.C10703i;
import p498v7.C10718w;
import p543x7.C11640m;
import p543x7.InterfaceC11630c;

/* JADX INFO: renamed from: c8.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1588l implements InterfaceC1578b {

    /* JADX INFO: renamed from: a */
    public final EnumC1587k f6481a;

    /* JADX INFO: renamed from: b */
    public final boolean f6482b;

    public C1588l(String str, EnumC1587k enumC1587k, boolean z9) {
        this.f6481a = enumC1587k;
        this.f6482b = z9;
    }

    @Override // p048c8.InterfaceC1578b
    /* JADX INFO: renamed from: a */
    public final InterfaceC11630c mo2694a(C10718w c10718w, C10703i c10703i, AbstractC3957c abstractC3957c) {
        if (c10718w.f42761Y) {
            return new C11640m(this);
        }
        AbstractC5359b.m12837b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        return "MergePaths{mode=" + this.f6481a + '}';
    }
}
