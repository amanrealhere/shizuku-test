package p390q9;

import android.os.Parcel;
import p371p9.BinderC8210b;
import p371p9.InterfaceC8209a;
import p419r9.AbstractC8924a;
import p444s9.AbstractC9428a;

/* JADX INFO: renamed from: q9.h */
/* JADX INFO: loaded from: classes.dex */
public final class C8557h extends AbstractC8924a {
    /* JADX INFO: renamed from: J */
    public final InterfaceC8209a m17654J(BinderC8210b binderC8210b, String str, int i11, BinderC8210b binderC8210b2) {
        Parcel parcelM18192x = m18192x();
        AbstractC9428a.m18591c(parcelM18192x, binderC8210b);
        parcelM18192x.writeString(str);
        parcelM18192x.writeInt(i11);
        AbstractC9428a.m18591c(parcelM18192x, binderC8210b2);
        Parcel parcelM18191w = m18191w(parcelM18192x, 2);
        InterfaceC8209a interfaceC8209aM17308J = BinderC8210b.m17308J(parcelM18191w.readStrongBinder());
        parcelM18191w.recycle();
        return interfaceC8209aM17308J;
    }

    /* JADX INFO: renamed from: K */
    public final InterfaceC8209a m17655K(BinderC8210b binderC8210b, String str, int i11, BinderC8210b binderC8210b2) {
        Parcel parcelM18192x = m18192x();
        AbstractC9428a.m18591c(parcelM18192x, binderC8210b);
        parcelM18192x.writeString(str);
        parcelM18192x.writeInt(i11);
        AbstractC9428a.m18591c(parcelM18192x, binderC8210b2);
        Parcel parcelM18191w = m18191w(parcelM18192x, 3);
        InterfaceC8209a interfaceC8209aM17308J = BinderC8210b.m17308J(parcelM18191w.readStrongBinder());
        parcelM18191w.recycle();
        return interfaceC8209aM17308J;
    }
}
