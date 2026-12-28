package p172g9;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import p088d9.C3973c;
import p168g5.C5069p;
import p189h9.AbstractC5365a;
import p444s9.AbstractC9428a;

/* JADX INFO: renamed from: g9.d */
/* JADX INFO: loaded from: classes.dex */
public final class C5100d extends AbstractC5365a {
    public static final Parcelable.Creator<C5100d> CREATOR = new C5069p(13);

    /* JADX INFO: renamed from: V1 */
    public static final Scope[] f23974V1 = new Scope[0];

    /* JADX INFO: renamed from: h2 */
    public static final C3973c[] f23975h2 = new C3973c[0];

    /* JADX INFO: renamed from: H */
    public Account f23976H;

    /* JADX INFO: renamed from: L */
    public C3973c[] f23977L;

    /* JADX INFO: renamed from: M */
    public C3973c[] f23978M;

    /* JADX INFO: renamed from: Q */
    public final boolean f23979Q;

    /* JADX INFO: renamed from: X */
    public final int f23980X;

    /* JADX INFO: renamed from: Y */
    public boolean f23981Y;

    /* JADX INFO: renamed from: Z */
    public final String f23982Z;

    /* JADX INFO: renamed from: a */
    public final int f23983a;

    /* JADX INFO: renamed from: b */
    public final int f23984b;

    /* JADX INFO: renamed from: c */
    public final int f23985c;

    /* JADX INFO: renamed from: d */
    public String f23986d;

    /* JADX INFO: renamed from: e */
    public IBinder f23987e;

    /* JADX INFO: renamed from: f */
    public Scope[] f23988f;

    /* JADX INFO: renamed from: s */
    public Bundle f23989s;

    public C5100d(int i11, int i12, int i13, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C3973c[] c3973cArr, C3973c[] c3973cArr2, boolean z9, int i14, boolean z11, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? f23974V1 : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        C3973c[] c3973cArr3 = f23975h2;
        C3973c[] c3973cArr4 = c3973cArr == null ? c3973cArr3 : c3973cArr;
        c3973cArr3 = c3973cArr2 != null ? c3973cArr2 : c3973cArr3;
        this.f23983a = i11;
        this.f23984b = i12;
        this.f23985c = i13;
        if ("com.google.android.gms".equals(str)) {
            this.f23986d = "com.google.android.gms";
        } else {
            this.f23986d = str;
        }
        if (i11 < 2) {
            account2 = null;
            if (iBinder != null) {
                int i15 = AbstractBinderC5094a.f23950i;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                InterfaceC5102e c5101d0 = iInterfaceQueryLocalInterface instanceof InterfaceC5102e ? (InterfaceC5102e) iInterfaceQueryLocalInterface : new C5101d0(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        C5101d0 c5101d1 = (C5101d0) c5101d0;
                        Parcel parcelM18191w = c5101d1.m18191w(c5101d1.m18192x(), 2);
                        Account account3 = (Account) AbstractC9428a.m18589a(parcelM18191w, Account.CREATOR);
                        parcelM18191w.recycle();
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                } catch (Throwable th2) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th2;
                }
            }
        } else {
            this.f23987e = iBinder;
            account2 = account;
        }
        this.f23976H = account2;
        this.f23988f = scopeArr2;
        this.f23989s = bundle2;
        this.f23977L = c3973cArr4;
        this.f23978M = c3973cArr3;
        this.f23979Q = z9;
        this.f23980X = i14;
        this.f23981Y = z11;
        this.f23982Z = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        C5069p.m12530a(this, parcel, i11);
    }
}
