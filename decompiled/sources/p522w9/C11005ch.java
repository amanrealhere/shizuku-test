package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.ch */
/* JADX INFO: loaded from: classes.dex */
public final class C11005ch extends AbstractC5365a {
    public static final Parcelable.Creator<C11005ch> CREATOR = new C10949a(16);

    /* JADX INFO: renamed from: H */
    public final String f43770H;

    /* JADX INFO: renamed from: a */
    public final int f43771a;

    /* JADX INFO: renamed from: b */
    public final int f43772b;

    /* JADX INFO: renamed from: c */
    public final int f43773c;

    /* JADX INFO: renamed from: d */
    public final int f43774d;

    /* JADX INFO: renamed from: e */
    public final int f43775e;

    /* JADX INFO: renamed from: f */
    public final int f43776f;

    /* JADX INFO: renamed from: s */
    public final boolean f43777s;

    public C11005ch(int i11, int i12, int i13, int i14, int i15, int i16, boolean z9, String str) {
        this.f43771a = i11;
        this.f43772b = i12;
        this.f43773c = i13;
        this.f43774d = i14;
        this.f43775e = i15;
        this.f43776f = i16;
        this.f43777s = z9;
        this.f43770H = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f43771a);
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(this.f43772b);
        AbstractC11178m1.m20484h(parcel, 3, 4);
        parcel.writeInt(this.f43773c);
        AbstractC11178m1.m20484h(parcel, 4, 4);
        parcel.writeInt(this.f43774d);
        AbstractC11178m1.m20484h(parcel, 5, 4);
        parcel.writeInt(this.f43775e);
        AbstractC11178m1.m20484h(parcel, 6, 4);
        parcel.writeInt(this.f43776f);
        AbstractC11178m1.m20484h(parcel, 7, 4);
        parcel.writeInt(this.f43777s ? 1 : 0);
        AbstractC11178m1.m20478b(parcel, this.f43770H, 8);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
