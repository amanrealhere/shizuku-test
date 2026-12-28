package ba;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p010a9.C0181f;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: ba.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1086b extends AbstractC5365a {
    public static final Parcelable.Creator<C1086b> CREATOR = new C0181f(18);

    /* JADX INFO: renamed from: a */
    public final int f4856a;

    /* JADX INFO: renamed from: b */
    public final int f4857b;

    /* JADX INFO: renamed from: c */
    public final Intent f4858c;

    public C1086b(int i11, int i12, Intent intent) {
        this.f4856a = i11;
        this.f4857b = i12;
        this.f4858c = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f4856a);
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(this.f4857b);
        AbstractC11178m1.m20477a(parcel, 3, this.f4858c, i11);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
