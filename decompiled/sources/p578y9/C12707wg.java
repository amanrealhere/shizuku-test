package p578y9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: y9.wg */
/* JADX INFO: loaded from: classes.dex */
public final class C12707wg extends AbstractC5365a {
    public static final Parcelable.Creator<C12707wg> CREATOR = new C12317b3(9);

    /* JADX INFO: renamed from: a */
    public final String f47132a;

    /* JADX INFO: renamed from: b */
    public final String f47133b;

    /* JADX INFO: renamed from: c */
    public final String f47134c;

    /* JADX INFO: renamed from: d */
    public final boolean f47135d;

    /* JADX INFO: renamed from: e */
    public final int f47136e;

    /* JADX INFO: renamed from: f */
    public final String f47137f;

    /* JADX INFO: renamed from: s */
    public final boolean f47138s;

    public C12707wg(String str, String str2, String str3, boolean z9, int i11, String str4, boolean z11) {
        this.f47132a = str;
        this.f47133b = str2;
        this.f47134c = str3;
        this.f47137f = str4;
        this.f47136e = i11;
        this.f47135d = z9;
        this.f47138s = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f47132a, 1);
        AbstractC11178m1.m20478b(parcel, this.f47133b, 2);
        AbstractC11178m1.m20478b(parcel, this.f47134c, 3);
        AbstractC11178m1.m20484h(parcel, 4, 4);
        parcel.writeInt(this.f47135d ? 1 : 0);
        AbstractC11178m1.m20484h(parcel, 5, 4);
        parcel.writeInt(this.f47136e);
        AbstractC11178m1.m20478b(parcel, this.f47137f, 6);
        AbstractC11178m1.m20484h(parcel, 7, 4);
        parcel.writeInt(this.f47138s ? 1 : 0);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
