package p010a9;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C0591e0;

/* JADX INFO: renamed from: a9.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0182g extends C0591e0 implements InterfaceC0176a {
    public static final Parcelable.Creator<C0182g> CREATOR = new C0181f(0);

    /* JADX INFO: renamed from: H */
    public float f537H;

    /* JADX INFO: renamed from: L */
    public int f538L;

    /* JADX INFO: renamed from: M */
    public int f539M;

    /* JADX INFO: renamed from: Q */
    public int f540Q;

    /* JADX INFO: renamed from: X */
    public int f541X;

    /* JADX INFO: renamed from: Y */
    public boolean f542Y;

    /* JADX INFO: renamed from: e */
    public float f543e;

    /* JADX INFO: renamed from: f */
    public float f544f;

    /* JADX INFO: renamed from: s */
    public int f545s;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeFloat(this.f543e);
        parcel.writeFloat(this.f544f);
        parcel.writeInt(this.f545s);
        parcel.writeFloat(this.f537H);
        parcel.writeInt(this.f538L);
        parcel.writeInt(this.f539M);
        parcel.writeInt(this.f540Q);
        parcel.writeInt(this.f541X);
        parcel.writeByte(this.f542Y ? (byte) 1 : (byte) 0);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
    }
}
