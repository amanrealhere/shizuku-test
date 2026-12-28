package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.mh */
/* JADX INFO: loaded from: classes.dex */
public final class C11194mh extends AbstractC5365a {
    public static final Parcelable.Creator<C11194mh> CREATOR = new C10949a(26);

    /* JADX INFO: renamed from: a */
    public final String f44026a;

    /* JADX INFO: renamed from: b */
    public final String f44027b;

    /* JADX INFO: renamed from: c */
    public final int f44028c;

    public C11194mh(String str, String str2, int i11) {
        this.f44026a = str;
        this.f44027b = str2;
        this.f44028c = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f44026a, 1);
        AbstractC11178m1.m20478b(parcel, this.f44027b, 2);
        AbstractC11178m1.m20484h(parcel, 3, 4);
        parcel.writeInt(this.f44028c);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
