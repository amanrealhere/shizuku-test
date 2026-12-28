package p318n7;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.AbstractC6405j;
import p578y9.AbstractC12365df;
import p606z6.C13038h;

/* JADX INFO: renamed from: n7.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7497c implements Parcelable {
    public static final Parcelable.Creator<C7497c> CREATOR = new C7495a(1);

    /* JADX INFO: renamed from: a */
    public final C13038h f31350a;

    /* JADX WARN: Code duplicated, block: B:6:0x0013  */
    public C7497c(Parcel inParcel) {
        C13038h data;
        AbstractC6405j.m14278f(inParcel, "inParcel");
        byte[] bArrCreateByteArray = inParcel.createByteArray();
        if (bArrCreateByteArray != null) {
            C13038h c13038h = C13038h.f48185b;
            data = AbstractC12365df.m21890a(bArrCreateByteArray);
            data = data == null ? C13038h.f48185b : data;
        }
        AbstractC6405j.m14278f(data, "data");
        this.f31350a = data;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        AbstractC6405j.m14278f(parcel, "parcel");
        C13038h c13038h = this.f31350a;
        c13038h.getClass();
        C13038h c13038h2 = C13038h.f48185b;
        parcel.writeByteArray(AbstractC12365df.m21892c(c13038h));
    }
}
