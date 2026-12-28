package p172g9;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p168g5.C5069p;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: g9.n */
/* JADX INFO: loaded from: classes.dex */
public final class C5111n extends AbstractC5365a {
    public static final Parcelable.Creator<C5111n> CREATOR = new C5069p(8);

    /* JADX INFO: renamed from: a */
    public final int f24019a;

    /* JADX INFO: renamed from: b */
    public final Account f24020b;

    /* JADX INFO: renamed from: c */
    public final int f24021c;

    /* JADX INFO: renamed from: d */
    public final GoogleSignInAccount f24022d;

    public C5111n(int i11, Account account, int i12, GoogleSignInAccount googleSignInAccount) {
        this.f24019a = i11;
        this.f24020b = account;
        this.f24021c = i12;
        this.f24022d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f24019a);
        AbstractC11178m1.m20477a(parcel, 2, this.f24020b, i11);
        AbstractC11178m1.m20484h(parcel, 3, 4);
        parcel.writeInt(this.f24021c);
        AbstractC11178m1.m20477a(parcel, 4, this.f24022d, i11);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
