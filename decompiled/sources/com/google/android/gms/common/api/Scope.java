package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p010a9.C0181f;
import p172g9.AbstractC5116s;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends AbstractC5365a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new C0181f(24);

    /* JADX INFO: renamed from: a */
    public final int f6820a;

    /* JADX INFO: renamed from: b */
    public final String f6821b;

    public Scope(int i11, String str) {
        AbstractC5116s.m12594d(str, "scopeUri must not be null or empty");
        this.f6820a = i11;
        this.f6821b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f6821b.equals(((Scope) obj).f6821b);
    }

    public final int hashCode() {
        return this.f6821b.hashCode();
    }

    public final String toString() {
        return this.f6821b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f6820a);
        AbstractC11178m1.m20478b(parcel, this.f6821b, 2);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
