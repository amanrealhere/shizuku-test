package p133f;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.AbstractC6405j;
import p010a9.C0181f;

/* JADX INFO: renamed from: f.j */
/* JADX INFO: loaded from: classes.dex */
public final class C4453j implements Parcelable {
    public static final Parcelable.Creator<C4453j> CREATOR = new C0181f(27);

    /* JADX INFO: renamed from: a */
    public final IntentSender f21979a;

    /* JADX INFO: renamed from: b */
    public final Intent f21980b;

    /* JADX INFO: renamed from: c */
    public final int f21981c;

    /* JADX INFO: renamed from: d */
    public final int f21982d;

    public C4453j(IntentSender intentSender, Intent intent, int i11, int i12) {
        this.f21979a = intentSender;
        this.f21980b = intent;
        this.f21981c = i11;
        this.f21982d = i12;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeParcelable(this.f21979a, i11);
        dest.writeParcelable(this.f21980b, i11);
        dest.writeInt(this.f21981c);
        dest.writeInt(this.f21982d);
    }
}
