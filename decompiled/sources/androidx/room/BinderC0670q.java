package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;

/* JADX INFO: renamed from: androidx.room.q */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC0670q extends Binder implements InterfaceC0647i {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0674s f3276g;

    public BinderC0670q(C0674s c0674s) {
        this.f3276g = c0674s;
        attachInterface(this, InterfaceC0647i.f3186a);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // androidx.room.InterfaceC0647i
    /* JADX INFO: renamed from: c */
    public final void mo2072c(String[] tables) {
        AbstractC6405j.m14278f(tables, "tables");
        C0674s c0674s = this.f3276g;
        AbstractC0878d0.m2345C(c0674s.f3284d, null, null, new C0154r0(tables, c0674s, (Continuation) null, 1), 3);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        String str = InterfaceC0647i.f3186a;
        if (i11 >= 1 && i11 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i11 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i11 != 1) {
            return super.onTransact(i11, parcel, parcel2, i12);
        }
        mo2072c(parcel.createStringArray());
        return true;
    }
}
