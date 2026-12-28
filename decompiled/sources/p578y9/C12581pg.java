package p578y9;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p371p9.BinderC8210b;
import p419r9.AbstractC8924a;

/* JADX INFO: renamed from: y9.pg */
/* JADX INFO: loaded from: classes.dex */
public final class C12581pg extends AbstractC8924a implements InterfaceC12617rg {
    /* JADX INFO: renamed from: J */
    public final C12563og m22119J(BinderC8210b binderC8210b) {
        C12563og c12563og;
        Parcel parcelM18192x = m18192x();
        int i11 = AbstractC12636t.f47053a;
        parcelM18192x.writeStrongBinder(binderC8210b);
        Parcel parcelM18188H = m18188H(parcelM18192x, 1);
        IBinder strongBinder = parcelM18188H.readStrongBinder();
        if (strongBinder == null) {
            c12563og = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizer");
            c12563og = iInterfaceQueryLocalInterface instanceof C12563og ? (C12563og) iInterfaceQueryLocalInterface : new C12563og(strongBinder);
        }
        parcelM18188H.recycle();
        return c12563og;
    }

    /* JADX INFO: renamed from: K */
    public final C12563og m22120K(BinderC8210b binderC8210b, C12707wg c12707wg) {
        C12563og c12563og;
        Parcel parcelM18192x = m18192x();
        int i11 = AbstractC12636t.f47053a;
        parcelM18192x.writeStrongBinder(binderC8210b);
        parcelM18192x.writeInt(1);
        c12707wg.writeToParcel(parcelM18192x, 0);
        Parcel parcelM18188H = m18188H(parcelM18192x, 2);
        IBinder strongBinder = parcelM18188H.readStrongBinder();
        if (strongBinder == null) {
            c12563og = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizer");
            c12563og = iInterfaceQueryLocalInterface instanceof C12563og ? (C12563og) iInterfaceQueryLocalInterface : new C12563og(strongBinder);
        }
        parcelM18188H.recycle();
        return c12563og;
    }
}
