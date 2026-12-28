package androidx.recyclerview.widget;

import p367p5.InterfaceC8163u;

/* JADX INFO: renamed from: androidx.recyclerview.widget.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0584b implements InterfaceC8163u {

    /* JADX INFO: renamed from: a */
    public final AbstractC0616t f2911a;

    public C0584b(AbstractC0616t abstractC0616t) {
        this.f2911a = abstractC0616t;
    }

    @Override // p367p5.InterfaceC8163u
    /* JADX INFO: renamed from: a */
    public final void mo1925a(int i11, int i12) {
        this.f2911a.notifyItemMoved(i11, i12);
    }

    @Override // p367p5.InterfaceC8163u
    /* JADX INFO: renamed from: b */
    public final void mo1926b(int i11, int i12) {
        this.f2911a.notifyItemRangeInserted(i11, i12);
    }

    @Override // p367p5.InterfaceC8163u
    /* JADX INFO: renamed from: c */
    public final void mo1927c(int i11, int i12) {
        this.f2911a.notifyItemRangeRemoved(i11, i12);
    }

    @Override // p367p5.InterfaceC8163u
    /* JADX INFO: renamed from: d */
    public final void mo1928d(int i11, int i12, Object obj) {
        this.f2911a.notifyItemRangeChanged(i11, i12, obj);
    }
}
