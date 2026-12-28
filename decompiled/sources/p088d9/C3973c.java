package p088d9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p010a9.C0181f;
import p143f9.C4679l;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: d9.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3973c extends AbstractC5365a {
    public static final Parcelable.Creator<C3973c> CREATOR = new C0181f(23);

    /* JADX INFO: renamed from: a */
    public final String f20687a;

    /* JADX INFO: renamed from: b */
    public final int f20688b;

    /* JADX INFO: renamed from: c */
    public final long f20689c;

    public C3973c(int i11, long j11, String str) {
        this.f20687a = str;
        this.f20688b = i11;
        this.f20689c = j11;
    }

    /* JADX INFO: renamed from: a */
    public final long m11405a() {
        long j11 = this.f20689c;
        return j11 == -1 ? this.f20688b : j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3973c) {
            C3973c c3973c = (C3973c) obj;
            String str = c3973c.f20687a;
            String str2 = this.f20687a;
            if (((str2 != null && str2.equals(str)) || (str2 == null && str == null)) && m11405a() == c3973c.m11405a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20687a, Long.valueOf(m11405a())});
    }

    public final String toString() {
        C4679l c4679l = new C4679l(this);
        c4679l.m12160y(this.f20687a, "name");
        c4679l.m12160y(Long.valueOf(m11405a()), "version");
        return c4679l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f20687a, 1);
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(this.f20688b);
        long jM11405a = m11405a();
        AbstractC11178m1.m20484h(parcel, 3, 8);
        parcel.writeLong(jM11405a);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }

    public C3973c(String str, long j11) {
        this.f20687a = str;
        this.f20689c = j11;
        this.f20688b = -1;
    }
}
