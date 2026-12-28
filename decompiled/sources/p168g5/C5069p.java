package p168g5;

import android.accounts.Account;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.MediaSessionCompat$QueueItem;
import androidx.media3.session.legacy.MediaSessionCompat$Token;
import androidx.media3.session.legacy.ParcelableVolumeInfo;
import androidx.media3.session.legacy.PlaybackStateCompat;
import androidx.media3.session.legacy.RatingCompat;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.ArrayList;
import java.util.Locale;
import p088d9.C3971a;
import p088d9.C3973c;
import p172g9.C5098c;
import p172g9.C5100d;
import p172g9.C5104g;
import p172g9.C5106i;
import p172g9.C5107j;
import p172g9.C5111n;
import p172g9.C5112o;
import p172g9.C5122y;
import p190ha.C5367b;
import p210i4.C5632f;
import p238j9.C6118b;
import p238j9.C6119c;
import p238j9.C6120d;
import p238j9.C6122f;
import p278l5.C6601l0;
import p278l5.C6602m;
import p303m5.C7166d;
import p303m5.C7172g;
import p303m5.C7173g0;
import p303m5.C7178j;
import p303m5.C7179j0;
import p303m5.C7182m;
import p303m5.C7193x;
import p522w9.AbstractC11159l1;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: g5.p */
/* JADX INFO: loaded from: classes.dex */
public final class C5069p implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23809a;

    public /* synthetic */ C5069p(int i11) {
        this.f23809a = i11;
    }

    /* JADX INFO: renamed from: a */
    public static void m12530a(C5100d c5100d, Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        int i12 = c5100d.f23983a;
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(i12);
        int i13 = c5100d.f23984b;
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(i13);
        int i14 = c5100d.f23985c;
        AbstractC11178m1.m20484h(parcel, 3, 4);
        parcel.writeInt(i14);
        AbstractC11178m1.m20478b(parcel, c5100d.f23986d, 4);
        IBinder iBinder = c5100d.f23987e;
        if (iBinder != null) {
            int iM20482f2 = AbstractC11178m1.m20482f(parcel, 5);
            parcel.writeStrongBinder(iBinder);
            AbstractC11178m1.m20483g(parcel, iM20482f2);
        }
        AbstractC11178m1.m20480d(parcel, 6, c5100d.f23988f, i11);
        Bundle bundle = c5100d.f23989s;
        if (bundle != null) {
            int iM20482f3 = AbstractC11178m1.m20482f(parcel, 7);
            parcel.writeBundle(bundle);
            AbstractC11178m1.m20483g(parcel, iM20482f3);
        }
        AbstractC11178m1.m20477a(parcel, 8, c5100d.f23976H, i11);
        AbstractC11178m1.m20480d(parcel, 10, c5100d.f23977L, i11);
        AbstractC11178m1.m20480d(parcel, 11, c5100d.f23978M, i11);
        boolean z9 = c5100d.f23979Q;
        AbstractC11178m1.m20484h(parcel, 12, 4);
        parcel.writeInt(z9 ? 1 : 0);
        int i15 = c5100d.f23980X;
        AbstractC11178m1.m20484h(parcel, 13, 4);
        parcel.writeInt(i15);
        boolean z11 = c5100d.f23981Y;
        AbstractC11178m1.m20484h(parcel, 14, 4);
        parcel.writeInt(z11 ? 1 : 0);
        AbstractC11178m1.m20478b(parcel, c5100d.f23982Z, 15);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f23809a) {
            case 0:
                return new MediaMetadataCompat(parcel);
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                Parcelable parcelable = parcel.readParcelable(null);
                parcelable.getClass();
                return new MediaSessionCompat$Token(parcelable, null);
            case 3:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.f2261a = parcel.readInt();
                parcelableVolumeInfo.f2263c = parcel.readInt();
                parcelableVolumeInfo.f2264d = parcel.readInt();
                parcelableVolumeInfo.f2265e = parcel.readInt();
                parcelableVolumeInfo.f2262b = parcel.readInt();
                return parcelableVolumeInfo;
            case 4:
                return new PlaybackStateCompat(parcel);
            case 5:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 6:
                int iM20461m = AbstractC11159l1.m20461m(parcel);
                ArrayList arrayListM20453e = null;
                int iM20457i = 0;
                while (parcel.dataPosition() < iM20461m) {
                    int i11 = parcel.readInt();
                    char c11 = (char) i11;
                    if (c11 == 1) {
                        iM20457i = AbstractC11159l1.m20457i(parcel, i11);
                    } else if (c11 != 2) {
                        AbstractC11159l1.m20460l(parcel, i11);
                    } else {
                        arrayListM20453e = AbstractC11159l1.m20453e(parcel, i11, C5104g.CREATOR);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m);
                return new C5107j(iM20457i, arrayListM20453e);
            case 7:
                int iM20461m2 = AbstractC11159l1.m20461m(parcel);
                int iM20457i2 = -1;
                int iM20457i3 = 0;
                int iM20457i4 = 0;
                int iM20457i5 = 0;
                int iM20457i6 = 0;
                String strM20450b = null;
                String strM20450b2 = null;
                long jM20458j = 0;
                long jM20458j2 = 0;
                while (parcel.dataPosition() < iM20461m2) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 1:
                            iM20457i3 = AbstractC11159l1.m20457i(parcel, i12);
                            break;
                        case 2:
                            iM20457i4 = AbstractC11159l1.m20457i(parcel, i12);
                            break;
                        case 3:
                            iM20457i5 = AbstractC11159l1.m20457i(parcel, i12);
                            break;
                        case 4:
                            jM20458j = AbstractC11159l1.m20458j(parcel, i12);
                            break;
                        case 5:
                            jM20458j2 = AbstractC11159l1.m20458j(parcel, i12);
                            break;
                        case 6:
                            strM20450b = AbstractC11159l1.m20450b(parcel, i12);
                            break;
                        case 7:
                            strM20450b2 = AbstractC11159l1.m20450b(parcel, i12);
                            break;
                        case '\b':
                            iM20457i6 = AbstractC11159l1.m20457i(parcel, i12);
                            break;
                        case '\t':
                            iM20457i2 = AbstractC11159l1.m20457i(parcel, i12);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i12);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m2);
                return new C5104g(iM20457i3, iM20457i4, iM20457i5, jM20458j, jM20458j2, strM20450b, strM20450b2, iM20457i6, iM20457i2);
            case 8:
                int iM20461m3 = AbstractC11159l1.m20461m(parcel);
                Account account = null;
                int iM20457i7 = 0;
                int iM20457i8 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < iM20461m3) {
                    int i13 = parcel.readInt();
                    char c12 = (char) i13;
                    if (c12 == 1) {
                        iM20457i7 = AbstractC11159l1.m20457i(parcel, i13);
                    } else if (c12 == 2) {
                        account = (Account) AbstractC11159l1.m20449a(parcel, i13, Account.CREATOR);
                    } else if (c12 == 3) {
                        iM20457i8 = AbstractC11159l1.m20457i(parcel, i13);
                    } else if (c12 != 4) {
                        AbstractC11159l1.m20460l(parcel, i13);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) AbstractC11159l1.m20449a(parcel, i13, GoogleSignInAccount.CREATOR);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m3);
                return new C5111n(iM20457i7, account, iM20457i8, googleSignInAccount);
            case 9:
                int iM20461m4 = AbstractC11159l1.m20461m(parcel);
                int iM20457i9 = 0;
                boolean zM20455g = false;
                boolean zM20455g2 = false;
                IBinder strongBinder = null;
                C3971a c3971a = null;
                while (parcel.dataPosition() < iM20461m4) {
                    int i14 = parcel.readInt();
                    char c13 = (char) i14;
                    if (c13 == 1) {
                        iM20457i9 = AbstractC11159l1.m20457i(parcel, i14);
                    } else if (c13 == 2) {
                        int iM20459k = AbstractC11159l1.m20459k(parcel, i14);
                        int iDataPosition = parcel.dataPosition();
                        if (iM20459k == 0) {
                            strongBinder = null;
                        } else {
                            strongBinder = parcel.readStrongBinder();
                            parcel.setDataPosition(iDataPosition + iM20459k);
                        }
                    } else if (c13 == 3) {
                        c3971a = (C3971a) AbstractC11159l1.m20449a(parcel, i14, C3971a.CREATOR);
                    } else if (c13 == 4) {
                        zM20455g = AbstractC11159l1.m20455g(parcel, i14);
                    } else if (c13 != 5) {
                        AbstractC11159l1.m20460l(parcel, i14);
                    } else {
                        zM20455g2 = AbstractC11159l1.m20455g(parcel, i14);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m4);
                return new C5112o(iM20457i9, strongBinder, c3971a, zM20455g, zM20455g2);
            case 10:
                int iM20461m5 = AbstractC11159l1.m20461m(parcel);
                int iM20457i10 = 0;
                int iM20457i11 = 0;
                int iM20457i12 = 0;
                boolean zM20455g3 = false;
                boolean zM20455g4 = false;
                while (parcel.dataPosition() < iM20461m5) {
                    int i15 = parcel.readInt();
                    char c14 = (char) i15;
                    if (c14 == 1) {
                        iM20457i10 = AbstractC11159l1.m20457i(parcel, i15);
                    } else if (c14 == 2) {
                        zM20455g3 = AbstractC11159l1.m20455g(parcel, i15);
                    } else if (c14 == 3) {
                        zM20455g4 = AbstractC11159l1.m20455g(parcel, i15);
                    } else if (c14 == 4) {
                        iM20457i11 = AbstractC11159l1.m20457i(parcel, i15);
                    } else if (c14 != 5) {
                        AbstractC11159l1.m20460l(parcel, i15);
                    } else {
                        iM20457i12 = AbstractC11159l1.m20457i(parcel, i15);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m5);
                return new C5106i(iM20457i10, iM20457i11, iM20457i12, zM20455g3, zM20455g4);
            case 11:
                int iM20461m6 = AbstractC11159l1.m20461m(parcel);
                int iM20457i13 = 0;
                Bundle bundle = null;
                C3973c[] c3973cArr = null;
                C5098c c5098c = null;
                while (parcel.dataPosition() < iM20461m6) {
                    int i16 = parcel.readInt();
                    char c15 = (char) i16;
                    if (c15 == 1) {
                        int iM20459k2 = AbstractC11159l1.m20459k(parcel, i16);
                        int iDataPosition2 = parcel.dataPosition();
                        if (iM20459k2 == 0) {
                            bundle = null;
                        } else {
                            Bundle bundle2 = parcel.readBundle();
                            parcel.setDataPosition(iDataPosition2 + iM20459k2);
                            bundle = bundle2;
                        }
                    } else if (c15 == 2) {
                        c3973cArr = (C3973c[]) AbstractC11159l1.m20452d(parcel, i16, C3973c.CREATOR);
                    } else if (c15 == 3) {
                        iM20457i13 = AbstractC11159l1.m20457i(parcel, i16);
                    } else if (c15 != 4) {
                        AbstractC11159l1.m20460l(parcel, i16);
                    } else {
                        c5098c = (C5098c) AbstractC11159l1.m20449a(parcel, i16, C5098c.CREATOR);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m6);
                C5122y c5122y = new C5122y();
                c5122y.f24046a = bundle;
                c5122y.f24047b = c3973cArr;
                c5122y.f24048c = iM20457i13;
                c5122y.f24049d = c5098c;
                return c5122y;
            case 12:
                int iM20461m7 = AbstractC11159l1.m20461m(parcel);
                C5106i c5106i = null;
                int[] iArrCreateIntArray = null;
                int[] iArrCreateIntArray2 = null;
                boolean zM20455g5 = false;
                boolean zM20455g6 = false;
                int iM20457i14 = 0;
                while (parcel.dataPosition() < iM20461m7) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            c5106i = (C5106i) AbstractC11159l1.m20449a(parcel, i17, C5106i.CREATOR);
                            break;
                        case 2:
                            zM20455g5 = AbstractC11159l1.m20455g(parcel, i17);
                            break;
                        case 3:
                            zM20455g6 = AbstractC11159l1.m20455g(parcel, i17);
                            break;
                        case 4:
                            int iM20459k3 = AbstractC11159l1.m20459k(parcel, i17);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iM20459k3 != 0) {
                                iArrCreateIntArray = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition3 + iM20459k3);
                            } else {
                                iArrCreateIntArray = null;
                            }
                            break;
                        case 5:
                            iM20457i14 = AbstractC11159l1.m20457i(parcel, i17);
                            break;
                        case 6:
                            int iM20459k4 = AbstractC11159l1.m20459k(parcel, i17);
                            int iDataPosition4 = parcel.dataPosition();
                            if (iM20459k4 != 0) {
                                iArrCreateIntArray2 = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition4 + iM20459k4);
                            } else {
                                iArrCreateIntArray2 = null;
                            }
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i17);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m7);
                return new C5098c(c5106i, zM20455g5, zM20455g6, iArrCreateIntArray, iM20457i14, iArrCreateIntArray2);
            case 13:
                int iM20461m8 = AbstractC11159l1.m20461m(parcel);
                Bundle bundle3 = new Bundle();
                Scope[] scopeArr = C5100d.f23974V1;
                String strM20450b3 = null;
                IBinder iBinder = null;
                Account account2 = null;
                String strM20450b4 = null;
                int iM20457i15 = 0;
                int iM20457i16 = 0;
                int iM20457i17 = 0;
                boolean zM20455g7 = false;
                int iM20457i18 = 0;
                boolean zM20455g8 = false;
                C3973c[] c3973cArr2 = C5100d.f23975h2;
                C3973c[] c3973cArr3 = c3973cArr2;
                while (parcel.dataPosition() < iM20461m8) {
                    int i18 = parcel.readInt();
                    switch ((char) i18) {
                        case 1:
                            iM20457i15 = AbstractC11159l1.m20457i(parcel, i18);
                            break;
                        case 2:
                            iM20457i16 = AbstractC11159l1.m20457i(parcel, i18);
                            break;
                        case 3:
                            iM20457i17 = AbstractC11159l1.m20457i(parcel, i18);
                            break;
                        case 4:
                            strM20450b3 = AbstractC11159l1.m20450b(parcel, i18);
                            break;
                        case 5:
                            int iM20459k5 = AbstractC11159l1.m20459k(parcel, i18);
                            int iDataPosition5 = parcel.dataPosition();
                            if (iM20459k5 != 0) {
                                IBinder strongBinder2 = parcel.readStrongBinder();
                                parcel.setDataPosition(iDataPosition5 + iM20459k5);
                                iBinder = strongBinder2;
                            } else {
                                iBinder = null;
                            }
                            break;
                        case 6:
                            scopeArr = (Scope[]) AbstractC11159l1.m20452d(parcel, i18, Scope.CREATOR);
                            break;
                        case 7:
                            int iM20459k6 = AbstractC11159l1.m20459k(parcel, i18);
                            int iDataPosition6 = parcel.dataPosition();
                            if (iM20459k6 != 0) {
                                Bundle bundle4 = parcel.readBundle();
                                parcel.setDataPosition(iDataPosition6 + iM20459k6);
                                bundle3 = bundle4;
                            } else {
                                bundle3 = null;
                            }
                            break;
                        case '\b':
                            account2 = (Account) AbstractC11159l1.m20449a(parcel, i18, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            AbstractC11159l1.m20460l(parcel, i18);
                            break;
                        case '\n':
                            c3973cArr2 = (C3973c[]) AbstractC11159l1.m20452d(parcel, i18, C3973c.CREATOR);
                            break;
                        case 11:
                            c3973cArr3 = (C3973c[]) AbstractC11159l1.m20452d(parcel, i18, C3973c.CREATOR);
                            break;
                        case '\f':
                            zM20455g7 = AbstractC11159l1.m20455g(parcel, i18);
                            break;
                        case '\r':
                            iM20457i18 = AbstractC11159l1.m20457i(parcel, i18);
                            break;
                        case 14:
                            zM20455g8 = AbstractC11159l1.m20455g(parcel, i18);
                            break;
                        case 15:
                            strM20450b4 = AbstractC11159l1.m20450b(parcel, i18);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m8);
                return new C5100d(iM20457i15, iM20457i16, iM20457i17, strM20450b3, iBinder, scopeArr, bundle3, account2, c3973cArr2, c3973cArr3, zM20455g7, iM20457i18, zM20455g8, strM20450b4);
            case 14:
                C5367b c5367b = new C5367b();
                c5367b.f24855L = ScoverState.TYPE_NFC_SMART_COVER;
                c5367b.f24857Q = -2;
                c5367b.f24859X = -2;
                c5367b.f24860Y = -2;
                c5367b.f24872l2 = Boolean.TRUE;
                c5367b.f24862a = parcel.readInt();
                c5367b.f24863b = (Integer) parcel.readSerializable();
                c5367b.f24864c = (Integer) parcel.readSerializable();
                c5367b.f24865d = (Integer) parcel.readSerializable();
                c5367b.f24866e = (Integer) parcel.readSerializable();
                c5367b.f24867f = (Integer) parcel.readSerializable();
                c5367b.f24879s = (Integer) parcel.readSerializable();
                c5367b.f24854H = (Integer) parcel.readSerializable();
                c5367b.f24855L = parcel.readInt();
                c5367b.f24856M = parcel.readString();
                c5367b.f24857Q = parcel.readInt();
                c5367b.f24859X = parcel.readInt();
                c5367b.f24860Y = parcel.readInt();
                c5367b.f24858V1 = parcel.readString();
                c5367b.f24868h2 = parcel.readString();
                c5367b.f24869i2 = parcel.readInt();
                c5367b.f24871k2 = (Integer) parcel.readSerializable();
                c5367b.f24873m2 = (Integer) parcel.readSerializable();
                c5367b.f24874n2 = (Integer) parcel.readSerializable();
                c5367b.f24875o2 = (Integer) parcel.readSerializable();
                c5367b.f24876p2 = (Integer) parcel.readSerializable();
                c5367b.f24877q2 = (Integer) parcel.readSerializable();
                c5367b.f24878r2 = (Integer) parcel.readSerializable();
                c5367b.f24882u2 = (Integer) parcel.readSerializable();
                c5367b.f24880s2 = (Integer) parcel.readSerializable();
                c5367b.f24881t2 = (Integer) parcel.readSerializable();
                c5367b.f24872l2 = (Boolean) parcel.readSerializable();
                c5367b.f24861Z = (Locale) parcel.readSerializable();
                c5367b.f24883v2 = (Boolean) parcel.readSerializable();
                c5367b.f24884w2 = (Integer) parcel.readSerializable();
                return c5367b;
            case 15:
                return new C5632f(parcel.readInt());
            case 16:
                int iM20461m9 = AbstractC11159l1.m20461m(parcel);
                boolean zM20455g9 = false;
                int iM20457i19 = 0;
                while (parcel.dataPosition() < iM20461m9) {
                    int i19 = parcel.readInt();
                    char c16 = (char) i19;
                    if (c16 == 1) {
                        zM20455g9 = AbstractC11159l1.m20455g(parcel, i19);
                    } else if (c16 != 2) {
                        AbstractC11159l1.m20460l(parcel, i19);
                    } else {
                        iM20457i19 = AbstractC11159l1.m20457i(parcel, i19);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m9);
                return new C6118b(iM20457i19, zM20455g9);
            case 17:
                int iM20461m10 = AbstractC11159l1.m20461m(parcel);
                PendingIntent pendingIntent = null;
                while (parcel.dataPosition() < iM20461m10) {
                    int i21 = parcel.readInt();
                    if (((char) i21) != 1) {
                        AbstractC11159l1.m20460l(parcel, i21);
                    } else {
                        pendingIntent = (PendingIntent) AbstractC11159l1.m20449a(parcel, i21, PendingIntent.CREATOR);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m10);
                return new C6119c(pendingIntent);
            case 18:
                int iM20461m11 = AbstractC11159l1.m20461m(parcel);
                int iM20457i20 = 0;
                boolean zM20455g10 = false;
                while (parcel.dataPosition() < iM20461m11) {
                    int i22 = parcel.readInt();
                    char c17 = (char) i22;
                    if (c17 == 1) {
                        iM20457i20 = AbstractC11159l1.m20457i(parcel, i22);
                    } else if (c17 != 2) {
                        AbstractC11159l1.m20460l(parcel, i22);
                    } else {
                        zM20455g10 = AbstractC11159l1.m20455g(parcel, i22);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m11);
                return new C6120d(iM20457i20, zM20455g10);
            case 19:
                int iM20461m12 = AbstractC11159l1.m20461m(parcel);
                int iM20457i21 = 0;
                int iM20457i22 = 0;
                int iM20457i23 = 0;
                Long lValueOf = null;
                Long lValueOf2 = null;
                while (parcel.dataPosition() < iM20461m12) {
                    int i23 = parcel.readInt();
                    char c18 = (char) i23;
                    if (c18 == 1) {
                        iM20457i21 = AbstractC11159l1.m20457i(parcel, i23);
                    } else if (c18 == 2) {
                        iM20457i22 = AbstractC11159l1.m20457i(parcel, i23);
                    } else if (c18 == 3) {
                        int iM20459k7 = AbstractC11159l1.m20459k(parcel, i23);
                        if (iM20459k7 == 0) {
                            lValueOf = null;
                        } else {
                            AbstractC11159l1.m20462n(parcel, iM20459k7, 8);
                            lValueOf = Long.valueOf(parcel.readLong());
                        }
                    } else if (c18 == 4) {
                        int iM20459k8 = AbstractC11159l1.m20459k(parcel, i23);
                        if (iM20459k8 == 0) {
                            lValueOf2 = null;
                        } else {
                            AbstractC11159l1.m20462n(parcel, iM20459k8, 8);
                            lValueOf2 = Long.valueOf(parcel.readLong());
                        }
                    } else if (c18 != 5) {
                        AbstractC11159l1.m20460l(parcel, i23);
                    } else {
                        iM20457i23 = AbstractC11159l1.m20457i(parcel, i23);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m12);
                return new C6122f(iM20457i21, iM20457i22, lValueOf, lValueOf2, iM20457i23);
            case 20:
                return new C6602m(parcel);
            case 21:
                return new C6601l0(parcel);
            case 22:
                return new C7166d(parcel);
            case 23:
                return new C7172g(parcel);
            case 24:
                return new C7178j(parcel);
            case 25:
                return new C7182m(parcel);
            case 26:
                return new C7193x(parcel);
            case 27:
                return new C7173g0(parcel);
            case 28:
                return new C7179j0(parcel);
            default:
                return new ParcelImpl(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        switch (this.f23809a) {
            case 0:
                return new MediaMetadataCompat[i11];
            case 1:
                return new MediaSessionCompat$QueueItem[i11];
            case 2:
                return new MediaSessionCompat$Token[i11];
            case 3:
                return new ParcelableVolumeInfo[i11];
            case 4:
                return new PlaybackStateCompat[i11];
            case 5:
                return new RatingCompat[i11];
            case 6:
                return new C5107j[i11];
            case 7:
                return new C5104g[i11];
            case 8:
                return new C5111n[i11];
            case 9:
                return new C5112o[i11];
            case 10:
                return new C5106i[i11];
            case 11:
                return new C5122y[i11];
            case 12:
                return new C5098c[i11];
            case 13:
                return new C5100d[i11];
            case 14:
                return new C5367b[i11];
            case 15:
                return new C5632f[i11];
            case 16:
                return new C6118b[i11];
            case 17:
                return new C6119c[i11];
            case 18:
                return new C6120d[i11];
            case 19:
                return new C6122f[i11];
            case 20:
                return new C6602m[i11];
            case 21:
                return new C6601l0[i11];
            case 22:
                return new C7166d[i11];
            case 23:
                return new C7172g[i11];
            case 24:
                return new C7178j[i11];
            case 25:
                return new C7182m[i11];
            case 26:
                return new C7193x[i11];
            case 27:
                return new C7173g0[i11];
            case 28:
                return new C7179j0[i11];
            default:
                return new ParcelImpl[i11];
        }
    }
}
