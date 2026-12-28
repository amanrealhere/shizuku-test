package p522w9;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p371p9.BinderC8210b;
import p419r9.AbstractC8924a;

/* JADX INFO: renamed from: w9.d */
/* JADX INFO: loaded from: classes.dex */
public final class C11006d extends AbstractC8924a implements InterfaceC11044f {
    /* JADX INFO: renamed from: J */
    public final C10987c m20356J(BinderC8210b binderC8210b, C10968b c10968b) {
        C10987c c10987c;
        Parcel parcelM18192x = m18192x();
        int i11 = AbstractC11290s.f44149a;
        parcelM18192x.writeStrongBinder(binderC8210b);
        parcelM18192x.writeInt(1);
        c10968b.writeToParcel(parcelM18192x, 0);
        Parcel parcelM18188H = m18188H(parcelM18192x, 1);
        IBinder strongBinder = parcelM18188H.readStrongBinder();
        if (strongBinder == null) {
            c10987c = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            c10987c = iInterfaceQueryLocalInterface instanceof C10987c ? (C10987c) iInterfaceQueryLocalInterface : new C10987c(strongBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", 2);
        }
        parcelM18188H.recycle();
        return c10987c;
    }
}
