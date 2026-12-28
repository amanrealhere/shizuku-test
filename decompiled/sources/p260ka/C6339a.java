package p260ka;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p167g4.AbstractC5050c;
import p167g4.C5049b;

/* JADX INFO: renamed from: ka.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6339a extends AbstractC5050c {
    public static final Parcelable.Creator<C6339a> CREATOR = new C5049b(3);

    /* JADX INFO: renamed from: c */
    public final int f27964c;

    /* JADX INFO: renamed from: d */
    public final int f27965d;

    /* JADX INFO: renamed from: e */
    public final boolean f27966e;

    /* JADX INFO: renamed from: f */
    public final boolean f27967f;

    /* JADX INFO: renamed from: s */
    public final boolean f27968s;

    public C6339a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f27964c = parcel.readInt();
        this.f27965d = parcel.readInt();
        this.f27966e = parcel.readInt() == 1;
        this.f27967f = parcel.readInt() == 1;
        this.f27968s = parcel.readInt() == 1;
    }

    @Override // p167g4.AbstractC5050c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f27964c);
        parcel.writeInt(this.f27965d);
        parcel.writeInt(this.f27966e ? 1 : 0);
        parcel.writeInt(this.f27967f ? 1 : 0);
        parcel.writeInt(this.f27968s ? 1 : 0);
    }

    public C6339a(BottomSheetBehavior bottomSheetBehavior) {
        super(AbsSavedState.EMPTY_STATE);
        this.f27964c = bottomSheetBehavior.f7033F2;
        this.f27965d = bottomSheetBehavior.f7064e;
        this.f27966e = bottomSheetBehavior.f7061b;
        this.f27967f = bottomSheetBehavior.f7028A2;
        this.f27968s = bottomSheetBehavior.f7029B2;
    }
}
