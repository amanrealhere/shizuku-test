package p534wx;

import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: wx.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C11567o implements InterfaceC11562j, InterfaceC11555c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC11562j f44682a;

    /* JADX INFO: renamed from: b */
    public final int f44683b;

    /* JADX INFO: renamed from: c */
    public final int f44684c;

    public C11567o(InterfaceC11562j sequence, int i11, int i12) {
        AbstractC6405j.m14278f(sequence, "sequence");
        this.f44682a = sequence;
        this.f44683b = i11;
        this.f44684c = i12;
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "startIndex should be non-negative, but is ").toString());
        }
        if (i12 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "endIndex should be non-negative, but is ").toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(i12, i11, "endIndex should be not less than startIndex, but was ", " < ").toString());
        }
    }

    @Override // p534wx.InterfaceC11555c
    /* JADX INFO: renamed from: a */
    public final InterfaceC11562j mo20802a(int i11) {
        int i12 = this.f44684c;
        int i13 = this.f44683b;
        return i11 >= i12 - i13 ? C11556d.f44658a : new C11567o(this.f44682a, i13 + i11, i12);
    }

    @Override // p534wx.InterfaceC11562j
    public final Iterator iterator() {
        return new C11560h(this);
    }

    @Override // p534wx.InterfaceC11555c
    public final InterfaceC11562j take() {
        int i11 = this.f44684c;
        int i12 = this.f44683b;
        if (2 >= i11 - i12) {
            return this;
        }
        return new C11567o(this.f44682a, i12, i12 + 2);
    }
}
