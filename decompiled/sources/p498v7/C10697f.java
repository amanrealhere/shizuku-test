package p498v7;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import p318n7.C7495a;

/* JADX INFO: renamed from: v7.f */
/* JADX INFO: loaded from: classes.dex */
public final class C10697f extends View.BaseSavedState {
    public static final Parcelable.Creator<C10697f> CREATOR = new C7495a(24);

    /* JADX INFO: renamed from: a */
    public String f42687a;

    /* JADX INFO: renamed from: b */
    public int f42688b;

    /* JADX INFO: renamed from: c */
    public float f42689c;

    /* JADX INFO: renamed from: d */
    public boolean f42690d;

    /* JADX INFO: renamed from: e */
    public String f42691e;

    /* JADX INFO: renamed from: f */
    public int f42692f;

    /* JADX INFO: renamed from: s */
    public int f42693s;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeString(this.f42687a);
        parcel.writeFloat(this.f42689c);
        parcel.writeInt(this.f42690d ? 1 : 0);
        parcel.writeString(this.f42691e);
        parcel.writeInt(this.f42692f);
        parcel.writeInt(this.f42693s);
    }
}
