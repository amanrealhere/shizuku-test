package p278l5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import p168g5.C5069p;

/* JADX INFO: renamed from: l5.m */
/* JADX INFO: loaded from: classes.dex */
public final class C6602m extends View.BaseSavedState {
    public static final Parcelable.Creator<C6602m> CREATOR = new C5069p(20);

    /* JADX INFO: renamed from: a */
    public final int f28858a;

    /* JADX INFO: renamed from: b */
    public final int f28859b;

    /* JADX INFO: renamed from: c */
    public final int f28860c;

    /* JADX INFO: renamed from: d */
    public final long f28861d;

    /* JADX INFO: renamed from: e */
    public final long f28862e;

    public C6602m(Parcelable parcelable, int i11, int i12, int i13, long j11, long j12) {
        super(parcelable);
        this.f28858a = i11;
        this.f28859b = i12;
        this.f28860c = i13;
        this.f28861d = j11;
        this.f28862e = j12;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f28858a);
        parcel.writeInt(this.f28859b);
        parcel.writeInt(this.f28860c);
        parcel.writeLong(this.f28861d);
        parcel.writeLong(this.f28862e);
    }

    public C6602m(Parcel parcel) {
        super(parcel);
        this.f28858a = parcel.readInt();
        this.f28859b = parcel.readInt();
        this.f28860c = parcel.readInt();
        this.f28861d = parcel.readLong();
        this.f28862e = parcel.readLong();
    }
}
