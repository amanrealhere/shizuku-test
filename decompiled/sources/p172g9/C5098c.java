package p172g9;

import android.os.Parcel;
import android.os.Parcelable;
import p168g5.C5069p;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: g9.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5098c extends AbstractC5365a {
    public static final Parcelable.Creator<C5098c> CREATOR = new C5069p(12);

    /* JADX INFO: renamed from: a */
    public final C5106i f23959a;

    /* JADX INFO: renamed from: b */
    public final boolean f23960b;

    /* JADX INFO: renamed from: c */
    public final boolean f23961c;

    /* JADX INFO: renamed from: d */
    public final int[] f23962d;

    /* JADX INFO: renamed from: e */
    public final int f23963e;

    /* JADX INFO: renamed from: f */
    public final int[] f23964f;

    public C5098c(C5106i c5106i, boolean z9, boolean z11, int[] iArr, int i11, int[] iArr2) {
        this.f23959a = c5106i;
        this.f23960b = z9;
        this.f23961c = z11;
        this.f23962d = iArr;
        this.f23963e = i11;
        this.f23964f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20477a(parcel, 1, this.f23959a, i11);
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(this.f23960b ? 1 : 0);
        AbstractC11178m1.m20484h(parcel, 3, 4);
        parcel.writeInt(this.f23961c ? 1 : 0);
        int[] iArr = this.f23962d;
        if (iArr != null) {
            int iM20482f2 = AbstractC11178m1.m20482f(parcel, 4);
            parcel.writeIntArray(iArr);
            AbstractC11178m1.m20483g(parcel, iM20482f2);
        }
        AbstractC11178m1.m20484h(parcel, 5, 4);
        parcel.writeInt(this.f23963e);
        int[] iArr2 = this.f23964f;
        if (iArr2 != null) {
            int iM20482f3 = AbstractC11178m1.m20482f(parcel, 6);
            parcel.writeIntArray(iArr2);
            AbstractC11178m1.m20483g(parcel, iM20482f3);
        }
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
