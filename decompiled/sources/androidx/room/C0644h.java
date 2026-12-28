package androidx.room;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: androidx.room.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0644h implements InterfaceC0647i {

    /* JADX INFO: renamed from: g */
    public IBinder f3180g;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3180g;
    }

    @Override // androidx.room.InterfaceC0647i
    /* JADX INFO: renamed from: c */
    public final void mo2072c(String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0647i.f3186a);
            parcelObtain.writeStringArray(strArr);
            this.f3180g.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
