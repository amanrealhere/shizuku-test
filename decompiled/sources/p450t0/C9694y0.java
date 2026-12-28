package p450t0;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.AbstractC6405j;
import p080d1.AbstractC3690a0;
import p080d1.AbstractC3692b0;
import p080d1.AbstractC3702h;
import p080d1.AbstractC3709o;
import p080d1.InterfaceC3710p;

/* JADX INFO: renamed from: t0.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9694y0 extends AbstractC3690a0 implements Parcelable, InterfaceC3710p, InterfaceC9679t0, InterfaceC9698z1 {
    public static final Parcelable.Creator<C9694y0> CREATOR = new C9685v0(2);

    /* JADX INFO: renamed from: b */
    public C9683u1 f40015b;

    public C9694y0(long j11) {
        C9683u1 c9683u1 = new C9683u1(j11);
        if (AbstractC3709o.f19854a.m15563p() != null) {
            C9683u1 c9683u2 = new C9683u1(j11);
            c9683u2.f19796a = 1;
            c9683u1.f19797b = c9683u2;
        }
        this.f40015b = c9683u1;
    }

    @Override // p080d1.InterfaceC3710p
    /* JADX INFO: renamed from: a */
    public final InterfaceC9689w1 mo10983a() {
        return C9664o0.f39924f;
    }

    /* JADX INFO: renamed from: d */
    public final long m18967d() {
        return ((C9683u1) AbstractC3709o.m10979t(this.f40015b, this)).f40003c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: e */
    public final AbstractC3692b0 mo10984e() {
        return this.f40015b;
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: f */
    public final AbstractC3692b0 mo11005f(AbstractC3692b0 abstractC3692b0, AbstractC3692b0 abstractC3692b1, AbstractC3692b0 abstractC3692b2) {
        if (((C9683u1) abstractC3692b1).f40003c == ((C9683u1) abstractC3692b2).f40003c) {
            return abstractC3692b1;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m18968g(long j11) {
        AbstractC3702h abstractC3702hM10970k;
        C9683u1 c9683u1 = (C9683u1) AbstractC3709o.m10968i(this.f40015b);
        if (c9683u1.f40003c != j11) {
            C9683u1 c9683u2 = this.f40015b;
            synchronized (AbstractC3709o.f19855b) {
                abstractC3702hM10970k = AbstractC3709o.m10970k();
                ((C9683u1) AbstractC3709o.m10974o(c9683u2, this, abstractC3702hM10970k, c9683u1)).f40003c = j11;
            }
            AbstractC3709o.m10973n(abstractC3702hM10970k, this);
        }
    }

    @Override // p450t0.InterfaceC9698z1
    public Object getValue() {
        return Long.valueOf(m18967d());
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: h */
    public final void mo10985h(AbstractC3692b0 abstractC3692b0) {
        AbstractC6405j.m14276d(abstractC3692b0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f40015b = (C9683u1) abstractC3692b0;
    }

    @Override // p450t0.InterfaceC9679t0
    public void setValue(Object obj) {
        m18968g(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((C9683u1) AbstractC3709o.m10968i(this.f40015b)).f40003c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(m18967d());
    }
}
