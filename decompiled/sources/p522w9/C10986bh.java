package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.bh */
/* JADX INFO: loaded from: classes.dex */
public final class C10986bh extends AbstractC5365a {
    public static final Parcelable.Creator<C10986bh> CREATOR = new C10949a(13);

    /* JADX INFO: renamed from: a */
    public final int f43759a;

    /* JADX INFO: renamed from: b */
    public final String[] f43760b;

    public C10986bh(String[] strArr, int i11) {
        this.f43759a = i11;
        this.f43760b = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f43759a);
        AbstractC11178m1.m20479c(parcel, 2, this.f43760b);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
