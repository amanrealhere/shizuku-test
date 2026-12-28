package p534wx;

import java.util.Iterator;
import mu.C7311a0;

/* JADX INFO: renamed from: wx.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C11568p implements InterfaceC11562j, InterfaceC11555c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC11562j f44685a;

    public C11568p(InterfaceC11562j interfaceC11562j) {
        this.f44685a = interfaceC11562j;
    }

    @Override // p534wx.InterfaceC11555c
    /* JADX INFO: renamed from: a */
    public final InterfaceC11562j mo20802a(int i11) {
        return i11 >= 2 ? C11556d.f44658a : new C11567o(this.f44685a, i11, 2);
    }

    @Override // p534wx.InterfaceC11562j
    public final Iterator iterator() {
        return new C7311a0(this);
    }

    @Override // p534wx.InterfaceC11555c
    public final InterfaceC11562j take() {
        return this;
    }
}
