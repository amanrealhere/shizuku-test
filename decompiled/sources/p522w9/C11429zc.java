package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.zc */
/* JADX INFO: loaded from: classes.dex */
public final class C11429zc extends AbstractC5365a {
    public static final Parcelable.Creator<C11429zc> CREATOR = new C10949a(5);

    /* JADX INFO: renamed from: a */
    public String f44321a;

    /* JADX INFO: renamed from: b */
    public String f44322b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f44321a, 2);
        AbstractC11178m1.m20478b(parcel, this.f44322b, 3);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
