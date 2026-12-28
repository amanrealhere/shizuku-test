package p010a9;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0276a;
import android.support.v4.media.AbstractC0277b;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.AbstractC0280b;
import android.view.ViewGroup;
import androidx.core.widget.C0327n;
import androidx.fragment.app.C0423b;
import androidx.fragment.app.C0425b1;
import androidx.fragment.app.C0427c;
import androidx.fragment.app.C0449h1;
import androidx.fragment.app.C0465l1;
import ba.C1086b;
import ba.C1089e;
import ba.C1090f;
import ba.C1091g;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p022b.C0956c;
import p028b5.C1023h;
import p028b5.C1024h0;
import p028b5.C1025i;
import p028b5.C1042q0;
import p088d9.C3971a;
import p088d9.C3973c;
import p133f.C4444a;
import p133f.C4453j;
import p172g9.C5111n;
import p172g9.C5112o;
import p522w9.AbstractC11159l1;

/* JADX INFO: renamed from: a9.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0181f implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f536a;

    public /* synthetic */ C0181f(int i11) {
        this.f536a = i11;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Bundle bundle;
        switch (this.f536a) {
            case 0:
                C0182g c0182g = new C0182g(-2, -2);
                c0182g.f543e = 0.0f;
                c0182g.f544f = 1.0f;
                c0182g.f545s = -1;
                c0182g.f537H = -1.0f;
                c0182g.f540Q = CustomCodeBase.CUSTOM_CODE_VALUE_MASK;
                c0182g.f541X = CustomCodeBase.CUSTOM_CODE_VALUE_MASK;
                c0182g.f543e = parcel.readFloat();
                c0182g.f544f = parcel.readFloat();
                c0182g.f545s = parcel.readInt();
                c0182g.f537H = parcel.readFloat();
                c0182g.f538L = parcel.readInt();
                c0182g.f539M = parcel.readInt();
                c0182g.f540Q = parcel.readInt();
                c0182g.f541X = parcel.readInt();
                c0182g.f542Y = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) c0182g).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c0182g).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c0182g).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c0182g).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c0182g).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c0182g).width = parcel.readInt();
                return c0182g;
            case 1:
                C0184i c0184i = new C0184i();
                c0184i.f555a = parcel.readInt();
                c0184i.f556b = parcel.readInt();
                return c0184i;
            case 2:
                return new MediaBrowserCompat$MediaItem(parcel);
            case 3:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                String strM602g = AbstractC0276a.m602g(mediaDescription);
                CharSequence charSequenceM604i = AbstractC0276a.m604i(mediaDescription);
                CharSequence charSequenceM603h = AbstractC0276a.m603h(mediaDescription);
                CharSequence charSequenceM598c = AbstractC0276a.m598c(mediaDescription);
                Bitmap bitmapM600e = AbstractC0276a.m600e(mediaDescription);
                Uri uriM601f = AbstractC0276a.m601f(mediaDescription);
                Bundle bundleM599d = AbstractC0276a.m599d(mediaDescription);
                if (bundleM599d != null) {
                    bundleM599d = AbstractC0280b.m616c(bundleM599d);
                }
                Uri uriM612a = bundleM599d != null ? (Uri) bundleM599d.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
                if (uriM612a == null) {
                    bundle = bundleM599d;
                } else if (bundleM599d.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && bundleM599d.size() == 2) {
                    bundle = null;
                } else {
                    bundleM599d.remove("android.support.v4.media.description.MEDIA_URI");
                    bundleM599d.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    bundle = bundleM599d;
                }
                if (uriM612a == null) {
                    uriM612a = AbstractC0277b.m612a(mediaDescription);
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(strM602g, charSequenceM604i, charSequenceM603h, charSequenceM598c, bitmapM600e, uriM601f, bundle, uriM612a);
                mediaDescriptionCompat.f817L = mediaDescription;
                return mediaDescriptionCompat;
            case 4:
                return new MediaMetadataCompat(parcel);
            case 5:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 6:
                C0327n c0327n = new C0327n(parcel);
                c0327n.f1579a = parcel.readInt();
                return c0327n;
            case 7:
                return new C0423b(parcel);
            case 8:
                return new C0427c(parcel);
            case 9:
                C0425b1 c0425b1 = new C0425b1();
                c0425b1.f1817a = parcel.readString();
                c0425b1.f1818b = parcel.readInt();
                return c0425b1;
            case 10:
                C0449h1 c0449h1 = new C0449h1();
                c0449h1.f1913e = null;
                c0449h1.f1914f = new ArrayList();
                c0449h1.f1915s = new ArrayList();
                c0449h1.f1909a = parcel.createStringArrayList();
                c0449h1.f1910b = parcel.createStringArrayList();
                c0449h1.f1911c = (C0423b[]) parcel.createTypedArray(C0423b.CREATOR);
                c0449h1.f1912d = parcel.readInt();
                c0449h1.f1913e = parcel.readString();
                c0449h1.f1914f = parcel.createStringArrayList();
                c0449h1.f1915s = parcel.createTypedArrayList(C0427c.CREATOR);
                c0449h1.f1908H = parcel.createTypedArrayList(C0425b1.CREATOR);
                return c0449h1;
            case 11:
                return new C0465l1(parcel);
            case 12:
                return new C0956c(parcel);
            case 13:
                return new C1025i(parcel);
            case 14:
                return new C1023h(parcel);
            case 15:
                return new C1024h0(parcel);
            case 16:
                return new C1042q0(parcel);
            case 17:
                int iM20461m = AbstractC11159l1.m20461m(parcel);
                String strM20450b = null;
                String strM20450b2 = null;
                String strM20450b3 = null;
                String strM20450b4 = null;
                Uri uri = null;
                String strM20450b5 = null;
                String strM20450b6 = null;
                ArrayList arrayListM20453e = null;
                String strM20450b7 = null;
                String strM20450b8 = null;
                long jM20458j = 0;
                int iM20457i = 0;
                while (parcel.dataPosition() < iM20461m) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            iM20457i = AbstractC11159l1.m20457i(parcel, i11);
                            break;
                        case 2:
                            strM20450b = AbstractC11159l1.m20450b(parcel, i11);
                            break;
                        case 3:
                            strM20450b2 = AbstractC11159l1.m20450b(parcel, i11);
                            break;
                        case 4:
                            strM20450b3 = AbstractC11159l1.m20450b(parcel, i11);
                            break;
                        case 5:
                            strM20450b4 = AbstractC11159l1.m20450b(parcel, i11);
                            break;
                        case 6:
                            uri = (Uri) AbstractC11159l1.m20449a(parcel, i11, Uri.CREATOR);
                            break;
                        case 7:
                            strM20450b5 = AbstractC11159l1.m20450b(parcel, i11);
                            break;
                        case '\b':
                            jM20458j = AbstractC11159l1.m20458j(parcel, i11);
                            break;
                        case '\t':
                            strM20450b6 = AbstractC11159l1.m20450b(parcel, i11);
                            break;
                        case '\n':
                            arrayListM20453e = AbstractC11159l1.m20453e(parcel, i11, Scope.CREATOR);
                            break;
                        case 11:
                            strM20450b7 = AbstractC11159l1.m20450b(parcel, i11);
                            break;
                        case '\f':
                            strM20450b8 = AbstractC11159l1.m20450b(parcel, i11);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i11);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m);
                return new GoogleSignInAccount(iM20457i, strM20450b, strM20450b2, strM20450b3, strM20450b4, uri, strM20450b5, jM20458j, strM20450b6, arrayListM20453e, strM20450b7, strM20450b8);
            case 18:
                int iM20461m2 = AbstractC11159l1.m20461m(parcel);
                Intent intent = null;
                int iM20457i2 = 0;
                int iM20457i3 = 0;
                while (parcel.dataPosition() < iM20461m2) {
                    int i12 = parcel.readInt();
                    char c11 = (char) i12;
                    if (c11 == 1) {
                        iM20457i2 = AbstractC11159l1.m20457i(parcel, i12);
                    } else if (c11 == 2) {
                        iM20457i3 = AbstractC11159l1.m20457i(parcel, i12);
                    } else if (c11 != 3) {
                        AbstractC11159l1.m20460l(parcel, i12);
                    } else {
                        intent = (Intent) AbstractC11159l1.m20449a(parcel, i12, Intent.CREATOR);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m2);
                return new C1086b(iM20457i2, iM20457i3, intent);
            case 19:
                int iM20461m3 = AbstractC11159l1.m20461m(parcel);
                ArrayList<String> arrayList = null;
                String strM20450b9 = null;
                while (parcel.dataPosition() < iM20461m3) {
                    int i13 = parcel.readInt();
                    char c12 = (char) i13;
                    if (c12 == 1) {
                        int iM20459k = AbstractC11159l1.m20459k(parcel, i13);
                        int iDataPosition = parcel.dataPosition();
                        if (iM20459k == 0) {
                            arrayList = null;
                        } else {
                            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                            parcel.setDataPosition(iDataPosition + iM20459k);
                            arrayList = arrayListCreateStringArrayList;
                        }
                    } else if (c12 != 2) {
                        AbstractC11159l1.m20460l(parcel, i13);
                    } else {
                        strM20450b9 = AbstractC11159l1.m20450b(parcel, i13);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m3);
                return new C1089e(strM20450b9, arrayList);
            case 20:
                int iM20461m4 = AbstractC11159l1.m20461m(parcel);
                C5111n c5111n = null;
                int iM20457i4 = 0;
                while (parcel.dataPosition() < iM20461m4) {
                    int i14 = parcel.readInt();
                    char c13 = (char) i14;
                    if (c13 == 1) {
                        iM20457i4 = AbstractC11159l1.m20457i(parcel, i14);
                    } else if (c13 != 2) {
                        AbstractC11159l1.m20460l(parcel, i14);
                    } else {
                        c5111n = (C5111n) AbstractC11159l1.m20449a(parcel, i14, C5111n.CREATOR);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m4);
                return new C1090f(iM20457i4, c5111n);
            case 21:
                int iM20461m5 = AbstractC11159l1.m20461m(parcel);
                C3971a c3971a = null;
                int iM20457i5 = 0;
                C5112o c5112o = null;
                while (parcel.dataPosition() < iM20461m5) {
                    int i15 = parcel.readInt();
                    char c14 = (char) i15;
                    if (c14 == 1) {
                        iM20457i5 = AbstractC11159l1.m20457i(parcel, i15);
                    } else if (c14 == 2) {
                        c3971a = (C3971a) AbstractC11159l1.m20449a(parcel, i15, C3971a.CREATOR);
                    } else if (c14 != 3) {
                        AbstractC11159l1.m20460l(parcel, i15);
                    } else {
                        c5112o = (C5112o) AbstractC11159l1.m20449a(parcel, i15, C5112o.CREATOR);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m5);
                return new C1091g(iM20457i5, c3971a, c5112o);
            case 22:
                int iM20461m6 = AbstractC11159l1.m20461m(parcel);
                PendingIntent pendingIntent = null;
                int iM20457i6 = 0;
                int iM20457i7 = 0;
                String strM20450b10 = null;
                while (parcel.dataPosition() < iM20461m6) {
                    int i16 = parcel.readInt();
                    char c15 = (char) i16;
                    if (c15 == 1) {
                        iM20457i6 = AbstractC11159l1.m20457i(parcel, i16);
                    } else if (c15 == 2) {
                        iM20457i7 = AbstractC11159l1.m20457i(parcel, i16);
                    } else if (c15 == 3) {
                        pendingIntent = (PendingIntent) AbstractC11159l1.m20449a(parcel, i16, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        AbstractC11159l1.m20460l(parcel, i16);
                    } else {
                        strM20450b10 = AbstractC11159l1.m20450b(parcel, i16);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m6);
                return new C3971a(iM20457i6, iM20457i7, pendingIntent, strM20450b10);
            case 23:
                int iM20461m7 = AbstractC11159l1.m20461m(parcel);
                long jM20458j2 = -1;
                int iM20457i8 = 0;
                String strM20450b11 = null;
                while (parcel.dataPosition() < iM20461m7) {
                    int i17 = parcel.readInt();
                    char c16 = (char) i17;
                    if (c16 == 1) {
                        strM20450b11 = AbstractC11159l1.m20450b(parcel, i17);
                    } else if (c16 == 2) {
                        iM20457i8 = AbstractC11159l1.m20457i(parcel, i17);
                    } else if (c16 != 3) {
                        AbstractC11159l1.m20460l(parcel, i17);
                    } else {
                        jM20458j2 = AbstractC11159l1.m20458j(parcel, i17);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m7);
                return new C3973c(iM20457i8, jM20458j2, strM20450b11);
            case 24:
                int iM20461m8 = AbstractC11159l1.m20461m(parcel);
                String strM20450b12 = null;
                int iM20457i9 = 0;
                while (parcel.dataPosition() < iM20461m8) {
                    int i18 = parcel.readInt();
                    char c17 = (char) i18;
                    if (c17 == 1) {
                        iM20457i9 = AbstractC11159l1.m20457i(parcel, i18);
                    } else if (c17 != 2) {
                        AbstractC11159l1.m20460l(parcel, i18);
                    } else {
                        strM20450b12 = AbstractC11159l1.m20450b(parcel, i18);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m8);
                return new Scope(iM20457i9, strM20450b12);
            case 25:
                int iM20461m9 = AbstractC11159l1.m20461m(parcel);
                String strM20450b13 = null;
                C3971a c3971a2 = null;
                int iM20457i10 = 0;
                PendingIntent pendingIntent2 = null;
                while (parcel.dataPosition() < iM20461m9) {
                    int i19 = parcel.readInt();
                    char c18 = (char) i19;
                    if (c18 == 1) {
                        iM20457i10 = AbstractC11159l1.m20457i(parcel, i19);
                    } else if (c18 == 2) {
                        strM20450b13 = AbstractC11159l1.m20450b(parcel, i19);
                    } else if (c18 == 3) {
                        pendingIntent2 = (PendingIntent) AbstractC11159l1.m20449a(parcel, i19, PendingIntent.CREATOR);
                    } else if (c18 != 4) {
                        AbstractC11159l1.m20460l(parcel, i19);
                    } else {
                        c3971a2 = (C3971a) AbstractC11159l1.m20449a(parcel, i19, C3971a.CREATOR);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m9);
                return new Status(iM20457i10, strM20450b13, pendingIntent2, c3971a2);
            case 26:
                AbstractC6405j.m14278f(parcel, "parcel");
                return new C4444a(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
            case 27:
                AbstractC6405j.m14278f(parcel, "inParcel");
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                AbstractC6405j.m14275c(parcelable);
                return new C4453j((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 28:
                return new androidx.media3.session.legacy.MediaBrowserCompat$MediaItem(parcel);
            default:
                androidx.media3.session.legacy.MediaDescriptionCompat mediaDescriptionCompatM1538a = androidx.media3.session.legacy.MediaDescriptionCompat.m1538a(MediaDescription.CREATOR.createFromParcel(parcel));
                mediaDescriptionCompatM1538a.getClass();
                return mediaDescriptionCompatM1538a;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        switch (this.f536a) {
            case 0:
                return new C0182g[i11];
            case 1:
                return new C0184i[i11];
            case 2:
                return new MediaBrowserCompat$MediaItem[i11];
            case 3:
                return new MediaDescriptionCompat[i11];
            case 4:
                return new MediaMetadataCompat[i11];
            case 5:
                return new RatingCompat[i11];
            case 6:
                return new C0327n[i11];
            case 7:
                return new C0423b[i11];
            case 8:
                return new C0427c[i11];
            case 9:
                return new C0425b1[i11];
            case 10:
                return new C0449h1[i11];
            case 11:
                return new C0465l1[i11];
            case 12:
                return new C0956c[i11];
            case 13:
                return new C1025i[i11];
            case 14:
                return new C1023h[i11];
            case 15:
                return new C1024h0[i11];
            case 16:
                return new C1042q0[i11];
            case 17:
                return new GoogleSignInAccount[i11];
            case 18:
                return new C1086b[i11];
            case 19:
                return new C1089e[i11];
            case 20:
                return new C1090f[i11];
            case 21:
                return new C1091g[i11];
            case 22:
                return new C3971a[i11];
            case 23:
                return new C3973c[i11];
            case 24:
                return new Scope[i11];
            case 25:
                return new Status[i11];
            case 26:
                return new C4444a[i11];
            case 27:
                return new C4453j[i11];
            case 28:
                return new androidx.media3.session.legacy.MediaBrowserCompat$MediaItem[i11];
            default:
                return new androidx.media3.session.legacy.MediaDescriptionCompat[i11];
        }
    }
}
