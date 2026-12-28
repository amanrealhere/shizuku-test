package p318n7;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.AbstractC6405j;
import p578y9.AbstractC12365df;
import p606z6.AbstractC13064w;
import p606z6.C13038h;
import p606z6.C13061t;
import p606z6.C13062u;
import p606z6.C13063v;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: n7.h */
/* JADX INFO: loaded from: classes.dex */
public final class C7502h implements Parcelable {
    public static final Parcelable.Creator<C7502h> CREATOR = new C7495a(6);

    /* JADX INFO: renamed from: a */
    public final AbstractC13064w f31358a;

    public C7502h(AbstractC13064w abstractC13064w) {
        this.f31358a = abstractC13064w;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12;
        AbstractC13064w abstractC13064w = this.f31358a;
        if (abstractC13064w instanceof C13062u) {
            i12 = 1;
        } else if (abstractC13064w instanceof C13063v) {
            i12 = 2;
        } else {
            if (!(abstractC13064w instanceof C13061t)) {
                throw new IllegalStateException("Unknown Result " + abstractC13064w);
            }
            i12 = 3;
        }
        parcel.writeInt(i12);
        C13038h data = abstractC13064w.mo22544a();
        AbstractC6405j.m14278f(data, "data");
        C13038h c13038h = C13038h.f48185b;
        parcel.writeByteArray(AbstractC12365df.m21892c(data));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    public C7502h(Parcel parcel) {
        C13038h data;
        AbstractC13064w c13061t;
        AbstractC13064w c13062u;
        int i11 = parcel.readInt();
        byte[] bArrCreateByteArray = parcel.createByteArray();
        if (bArrCreateByteArray != null) {
            C13038h c13038h = C13038h.f48185b;
            data = AbstractC12365df.m21890a(bArrCreateByteArray);
            data = data == null ? C13038h.f48185b : data;
        }
        AbstractC6405j.m14278f(data, "data");
        if (i11 == 1) {
            c13062u = new C13062u();
        } else {
            if (i11 == 2) {
                c13061t = new C13063v(data);
            } else if (i11 == 3) {
                c13061t = new C13061t(data);
            } else {
                throw new IllegalStateException(AbstractC8471a.m17545f(i11, "Unknown result type "));
            }
            c13062u = c13061t;
        }
        this.f31358a = c13062u;
    }
}
