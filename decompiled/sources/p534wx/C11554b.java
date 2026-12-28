package p534wx;

import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7311a0;

/* JADX INFO: renamed from: wx.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C11554b implements InterfaceC11562j, InterfaceC11555c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC11562j f44656a;

    /* JADX INFO: renamed from: b */
    public final int f44657b;

    public C11554b(InterfaceC11562j sequence, int i11) {
        AbstractC6405j.m14278f(sequence, "sequence");
        this.f44656a = sequence;
        this.f44657b = i11;
        if (i11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i11 + '.').toString());
    }

    @Override // p534wx.InterfaceC11555c
    /* JADX INFO: renamed from: a */
    public final InterfaceC11562j mo20802a(int i11) {
        int i12 = this.f44657b + i11;
        return i12 < 0 ? new C11554b(this, i11) : new C11554b(this.f44656a, i12);
    }

    @Override // p534wx.InterfaceC11562j
    public final Iterator iterator() {
        return new C7311a0(this);
    }

    @Override // p534wx.InterfaceC11555c
    public final InterfaceC11562j take() {
        int i11 = this.f44657b;
        int i12 = i11 + 2;
        return i12 < 0 ? new C11568p(this) : new C11567o(this.f44656a, i11, i12);
    }
}
