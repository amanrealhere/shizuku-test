package p450t0;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.AbstractC6405j;
import p080d1.AbstractC3690a0;
import p080d1.AbstractC3692b0;
import p080d1.AbstractC3702h;
import p080d1.AbstractC3709o;
import p080d1.InterfaceC3710p;

/* JADX INFO: renamed from: t0.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9691x0 extends AbstractC3690a0 implements Parcelable, InterfaceC3710p, InterfaceC9679t0, InterfaceC9698z1 {
    public static final Parcelable.Creator<C9691x0> CREATOR = new C9685v0(1);

    /* JADX INFO: renamed from: b */
    public C9680t1 f40010b;

    public C9691x0(int i11) {
        C9680t1 c9680t1 = new C9680t1(i11);
        if (AbstractC3709o.f19854a.m15563p() != null) {
            C9680t1 c9680t2 = new C9680t1(i11);
            c9680t2.f19796a = 1;
            c9680t1.f19797b = c9680t2;
        }
        this.f40010b = c9680t1;
    }

    @Override // p080d1.InterfaceC3710p
    /* JADX INFO: renamed from: a */
    public final InterfaceC9689w1 mo10983a() {
        return C9664o0.f39924f;
    }

    /* JADX INFO: renamed from: d */
    public final int m18965d() {
        return ((C9680t1) AbstractC3709o.m10979t(this.f40010b, this)).f40000c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: e */
    public final AbstractC3692b0 mo10984e() {
        return this.f40010b;
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: f */
    public final AbstractC3692b0 mo11005f(AbstractC3692b0 abstractC3692b0, AbstractC3692b0 abstractC3692b1, AbstractC3692b0 abstractC3692b2) {
        if (((C9680t1) abstractC3692b1).f40000c == ((C9680t1) abstractC3692b2).f40000c) {
            return abstractC3692b1;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m18966g(int i11) {
        AbstractC3702h abstractC3702hM10970k;
        C9680t1 c9680t1 = (C9680t1) AbstractC3709o.m10968i(this.f40010b);
        if (c9680t1.f40000c != i11) {
            C9680t1 c9680t2 = this.f40010b;
            synchronized (AbstractC3709o.f19855b) {
                abstractC3702hM10970k = AbstractC3709o.m10970k();
                ((C9680t1) AbstractC3709o.m10974o(c9680t2, this, abstractC3702hM10970k, c9680t1)).f40000c = i11;
            }
            AbstractC3709o.m10973n(abstractC3702hM10970k, this);
        }
    }

    @Override // p450t0.InterfaceC9698z1
    public Object getValue() {
        return Integer.valueOf(m18965d());
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: h */
    public final void mo10985h(AbstractC3692b0 abstractC3692b0) {
        AbstractC6405j.m14276d(abstractC3692b0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f40010b = (C9680t1) abstractC3692b0;
    }

    @Override // p450t0.InterfaceC9679t0
    public void setValue(Object obj) {
        m18966g(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((C9680t1) AbstractC3709o.m10968i(this.f40010b)).f40000c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(m18965d());
    }
}
