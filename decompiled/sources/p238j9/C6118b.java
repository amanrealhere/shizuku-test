package p238j9;

import android.os.Parcel;
import android.os.Parcelable;
import p168g5.C5069p;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: j9.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6118b extends AbstractC5365a {
    public static final Parcelable.Creator<C6118b> CREATOR = new C5069p(16);

    /* JADX INFO: renamed from: a */
    public final boolean f27225a;

    /* JADX INFO: renamed from: b */
    public final int f27226b;

    public C6118b(int i11, boolean z9) {
        this.f27225a = z9;
        this.f27226b = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f27225a ? 1 : 0);
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(this.f27226b);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
