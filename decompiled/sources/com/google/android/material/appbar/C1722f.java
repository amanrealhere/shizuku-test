package com.google.android.material.appbar;

import android.os.Parcel;
import android.os.Parcelable;
import p167g4.AbstractC5050c;

/* JADX INFO: renamed from: com.google.android.material.appbar.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1722f extends AbstractC5050c {
    public static final Parcelable.Creator<C1722f> CREATOR = new C1721e();

    /* JADX INFO: renamed from: H */
    public boolean f6982H;

    /* JADX INFO: renamed from: L */
    public int f6983L;

    /* JADX INFO: renamed from: M */
    public int f6984M;

    /* JADX INFO: renamed from: c */
    public boolean f6985c;

    /* JADX INFO: renamed from: d */
    public boolean f6986d;

    /* JADX INFO: renamed from: e */
    public boolean f6987e;

    /* JADX INFO: renamed from: f */
    public int f6988f;

    /* JADX INFO: renamed from: s */
    public float f6989s;

    public C1722f(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f6985c = parcel.readByte() != 0;
        this.f6986d = parcel.readByte() != 0;
        this.f6987e = parcel.readByte() != 0;
        this.f6988f = parcel.readInt();
        this.f6989s = parcel.readFloat();
        this.f6982H = parcel.readByte() != 0;
        this.f6983L = parcel.readInt();
        this.f6984M = parcel.readInt();
    }

    @Override // p167g4.AbstractC5050c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeByte(this.f6985c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6986d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6987e ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f6988f);
        parcel.writeFloat(this.f6989s);
        parcel.writeByte(this.f6982H ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f6983L);
        parcel.writeInt(this.f6984M);
    }
}
