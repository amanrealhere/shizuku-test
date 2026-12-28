package p578y9;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p371p9.BinderC8210b;
import p419r9.AbstractC8924a;

/* JADX INFO: renamed from: y9.d5 */
/* JADX INFO: loaded from: classes.dex */
public final class C12355d5 extends AbstractC8924a implements InterfaceC12393f7 {
    /* JADX INFO: renamed from: J */
    public final C12336c4 m21884J(BinderC8210b binderC8210b, C12738yb c12738yb) {
        C12336c4 c12336c4;
        Parcel parcelM18192x = m18192x();
        int i11 = AbstractC12636t.f47053a;
        parcelM18192x.writeStrongBinder(binderC8210b);
        parcelM18192x.writeInt(1);
        c12738yb.writeToParcel(parcelM18192x, 0);
        Parcel parcelM18188H = m18188H(parcelM18192x, 1);
        IBinder strongBinder = parcelM18188H.readStrongBinder();
        if (strongBinder == null) {
            c12336c4 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.text.internal.client.INativeTextRecognizer");
            c12336c4 = iInterfaceQueryLocalInterface instanceof C12336c4 ? (C12336c4) iInterfaceQueryLocalInterface : new C12336c4(strongBinder, "com.google.android.gms.vision.text.internal.client.INativeTextRecognizer", 3);
        }
        parcelM18188H.recycle();
        return c12336c4;
    }
}
