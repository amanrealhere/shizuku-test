package p238j9;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import p168g5.C5069p;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: j9.c */
/* JADX INFO: loaded from: classes.dex */
public final class C6119c extends AbstractC5365a {
    public static final Parcelable.Creator<C6119c> CREATOR = new C5069p(17);

    /* JADX INFO: renamed from: a */
    public final PendingIntent f27227a;

    public C6119c(PendingIntent pendingIntent) {
        this.f27227a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20477a(parcel, 1, this.f27227a, i11);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
