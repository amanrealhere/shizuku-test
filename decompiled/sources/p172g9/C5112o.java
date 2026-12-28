package p172g9;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import p088d9.C3971a;
import p168g5.C5069p;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: g9.o */
/* JADX INFO: loaded from: classes.dex */
public final class C5112o extends AbstractC5365a {
    public static final Parcelable.Creator<C5112o> CREATOR = new C5069p(9);

    /* JADX INFO: renamed from: a */
    public final int f24023a;

    /* JADX INFO: renamed from: b */
    public final IBinder f24024b;

    /* JADX INFO: renamed from: c */
    public final C3971a f24025c;

    /* JADX INFO: renamed from: d */
    public final boolean f24026d;

    /* JADX INFO: renamed from: e */
    public final boolean f24027e;

    public C5112o(int i11, IBinder iBinder, C3971a c3971a, boolean z9, boolean z11) {
        this.f24023a = i11;
        this.f24024b = iBinder;
        this.f24025c = c3971a;
        this.f24026d = z9;
        this.f24027e = z11;
    }

    public final boolean equals(Object obj) {
        Object c5101d0;
        if (obj == null) {
            return false;
        }
        if (this != obj) {
            if (!(obj instanceof C5112o)) {
                return false;
            }
            C5112o c5112o = (C5112o) obj;
            if (!this.f24025c.equals(c5112o.f24025c)) {
                return false;
            }
            Object c5101d1 = null;
            IBinder iBinder = this.f24024b;
            if (iBinder == null) {
                c5101d0 = null;
            } else {
                int i11 = AbstractBinderC5094a.f23950i;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                c5101d0 = iInterfaceQueryLocalInterface instanceof InterfaceC5102e ? (InterfaceC5102e) iInterfaceQueryLocalInterface : new C5101d0(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
            }
            IBinder iBinder2 = c5112o.f24024b;
            if (iBinder2 != null) {
                int i12 = AbstractBinderC5094a.f23950i;
                IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                c5101d1 = iInterfaceQueryLocalInterface2 instanceof InterfaceC5102e ? (InterfaceC5102e) iInterfaceQueryLocalInterface2 : new C5101d0(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 1);
            }
            if (!AbstractC5116s.m12598h(c5101d0, c5101d1)) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f24023a);
        IBinder iBinder = this.f24024b;
        if (iBinder != null) {
            int iM20482f2 = AbstractC11178m1.m20482f(parcel, 2);
            parcel.writeStrongBinder(iBinder);
            AbstractC11178m1.m20483g(parcel, iM20482f2);
        }
        AbstractC11178m1.m20477a(parcel, 3, this.f24025c, i11);
        AbstractC11178m1.m20484h(parcel, 4, 4);
        parcel.writeInt(this.f24026d ? 1 : 0);
        AbstractC11178m1.m20484h(parcel, 5, 4);
        parcel.writeInt(this.f24027e ? 1 : 0);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
