package p578y9;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p522w9.AbstractC11159l1;

/* JADX INFO: renamed from: y9.b3 */
/* JADX INFO: loaded from: classes.dex */
public final class C12317b3 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46625a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f46625a) {
            case 0:
                int iM20461m = AbstractC11159l1.m20461m(parcel);
                float fM20456h = 0.0f;
                int iM20457i = 0;
                int iM20457i2 = 0;
                int iM20457i3 = 0;
                int iM20457i4 = 0;
                while (parcel.dataPosition() < iM20461m) {
                    int i11 = parcel.readInt();
                    char c11 = (char) i11;
                    if (c11 == 2) {
                        iM20457i = AbstractC11159l1.m20457i(parcel, i11);
                    } else if (c11 == 3) {
                        iM20457i2 = AbstractC11159l1.m20457i(parcel, i11);
                    } else if (c11 == 4) {
                        iM20457i3 = AbstractC11159l1.m20457i(parcel, i11);
                    } else if (c11 == 5) {
                        iM20457i4 = AbstractC11159l1.m20457i(parcel, i11);
                    } else if (c11 != 6) {
                        AbstractC11159l1.m20460l(parcel, i11);
                    } else {
                        fM20456h = AbstractC11159l1.m20456h(parcel, i11);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m);
                return new C12298a2(fM20456h, iM20457i, iM20457i2, iM20457i3, iM20457i4);
            case 1:
                int iM20461m2 = AbstractC11159l1.m20461m(parcel);
                int iM20457i5 = 0;
                boolean zM20455g = false;
                int iM20457i6 = 0;
                int iM20457i7 = 0;
                C12722xd[] c12722xdArr = null;
                C12298a2 c12298a2 = null;
                C12298a2 c12298a3 = null;
                C12298a2 c12298a4 = null;
                String strM20450b = null;
                String strM20450b2 = null;
                float fM20456h2 = 0.0f;
                while (parcel.dataPosition() < iM20461m2) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 2:
                            c12722xdArr = (C12722xd[]) AbstractC11159l1.m20452d(parcel, i12, C12722xd.CREATOR);
                            break;
                        case 3:
                            c12298a2 = (C12298a2) AbstractC11159l1.m20449a(parcel, i12, C12298a2.CREATOR);
                            break;
                        case 4:
                            c12298a3 = (C12298a2) AbstractC11159l1.m20449a(parcel, i12, C12298a2.CREATOR);
                            break;
                        case 5:
                            c12298a4 = (C12298a2) AbstractC11159l1.m20449a(parcel, i12, C12298a2.CREATOR);
                            break;
                        case 6:
                            strM20450b = AbstractC11159l1.m20450b(parcel, i12);
                            break;
                        case 7:
                            fM20456h2 = AbstractC11159l1.m20456h(parcel, i12);
                            break;
                        case '\b':
                            strM20450b2 = AbstractC11159l1.m20450b(parcel, i12);
                            break;
                        case '\t':
                            iM20457i5 = AbstractC11159l1.m20457i(parcel, i12);
                            break;
                        case '\n':
                            zM20455g = AbstractC11159l1.m20455g(parcel, i12);
                            break;
                        case 11:
                            iM20457i6 = AbstractC11159l1.m20457i(parcel, i12);
                            break;
                        case '\f':
                            iM20457i7 = AbstractC11159l1.m20457i(parcel, i12);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i12);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m2);
                return new C12412g8(c12722xdArr, c12298a2, c12298a3, c12298a4, strM20450b, fM20456h2, strM20450b2, iM20457i5, zM20455g, iM20457i6, iM20457i7);
            case 2:
                int iM20461m3 = AbstractC11159l1.m20461m(parcel);
                while (parcel.dataPosition() < iM20461m3) {
                    AbstractC11159l1.m20460l(parcel, parcel.readInt());
                }
                AbstractC11159l1.m20454f(parcel, iM20461m3);
                return new C12414ga();
            case 3:
                int iM20461m4 = AbstractC11159l1.m20461m(parcel);
                String strM20450b3 = null;
                while (parcel.dataPosition() < iM20461m4) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 2) {
                        AbstractC11159l1.m20460l(parcel, i13);
                    } else {
                        strM20450b3 = AbstractC11159l1.m20450b(parcel, i13);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m4);
                return new C12738yb(strM20450b3);
            case 4:
                int iM20461m5 = AbstractC11159l1.m20461m(parcel);
                boolean zM20455g2 = false;
                C12414ga[] c12414gaArr = null;
                C12298a2 c12298a5 = null;
                C12298a2 c12298a6 = null;
                String strM20450b4 = null;
                String strM20450b5 = null;
                float fM20456h3 = 0.0f;
                while (parcel.dataPosition() < iM20461m5) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 2:
                            c12414gaArr = (C12414ga[]) AbstractC11159l1.m20452d(parcel, i14, C12414ga.CREATOR);
                            break;
                        case 3:
                            c12298a5 = (C12298a2) AbstractC11159l1.m20449a(parcel, i14, C12298a2.CREATOR);
                            break;
                        case 4:
                            c12298a6 = (C12298a2) AbstractC11159l1.m20449a(parcel, i14, C12298a2.CREATOR);
                            break;
                        case 5:
                            strM20450b4 = AbstractC11159l1.m20450b(parcel, i14);
                            break;
                        case 6:
                            fM20456h3 = AbstractC11159l1.m20456h(parcel, i14);
                            break;
                        case 7:
                            strM20450b5 = AbstractC11159l1.m20450b(parcel, i14);
                            break;
                        case '\b':
                            zM20455g2 = AbstractC11159l1.m20455g(parcel, i14);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i14);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m5);
                return new C12722xd(c12414gaArr, c12298a5, c12298a6, strM20450b4, fM20456h3, strM20450b5, zM20455g2);
            case 5:
                int iM20461m6 = AbstractC11159l1.m20461m(parcel);
                String strM20450b6 = null;
                Rect rect = null;
                ArrayList arrayListM20453e = null;
                String strM20450b7 = null;
                ArrayList arrayListM20453e2 = null;
                while (parcel.dataPosition() < iM20461m6) {
                    int i15 = parcel.readInt();
                    char c12 = (char) i15;
                    if (c12 == 1) {
                        strM20450b6 = AbstractC11159l1.m20450b(parcel, i15);
                    } else if (c12 == 2) {
                        rect = (Rect) AbstractC11159l1.m20449a(parcel, i15, Rect.CREATOR);
                    } else if (c12 == 3) {
                        arrayListM20453e = AbstractC11159l1.m20453e(parcel, i15, Point.CREATOR);
                    } else if (c12 == 4) {
                        strM20450b7 = AbstractC11159l1.m20450b(parcel, i15);
                    } else if (c12 != 5) {
                        AbstractC11159l1.m20460l(parcel, i15);
                    } else {
                        arrayListM20453e2 = AbstractC11159l1.m20453e(parcel, i15, C12671ug.CREATOR);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m6);
                return new C12635sg(strM20450b6, rect, arrayListM20453e, strM20450b7, arrayListM20453e2);
            case 6:
                int iM20461m7 = AbstractC11159l1.m20461m(parcel);
                Rect rect2 = null;
                String strM20450b8 = null;
                String strM20450b9 = null;
                ArrayList arrayListM20453e3 = null;
                ArrayList arrayListM20453e4 = null;
                float fM20456h4 = 0.0f;
                float fM20456h5 = 0.0f;
                while (parcel.dataPosition() < iM20461m7) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 1:
                            strM20450b8 = AbstractC11159l1.m20450b(parcel, i16);
                            break;
                        case 2:
                            rect2 = (Rect) AbstractC11159l1.m20449a(parcel, i16, Rect.CREATOR);
                            break;
                        case 3:
                            arrayListM20453e3 = AbstractC11159l1.m20453e(parcel, i16, Point.CREATOR);
                            break;
                        case 4:
                            strM20450b9 = AbstractC11159l1.m20450b(parcel, i16);
                            break;
                        case 5:
                            fM20456h4 = AbstractC11159l1.m20456h(parcel, i16);
                            break;
                        case 6:
                            fM20456h5 = AbstractC11159l1.m20456h(parcel, i16);
                            break;
                        case 7:
                            arrayListM20453e4 = AbstractC11159l1.m20453e(parcel, i16, C12725xg.CREATOR);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i16);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m7);
                return new C12653tg(fM20456h4, fM20456h5, rect2, strM20450b8, strM20450b9, arrayListM20453e3, arrayListM20453e4);
            case 7:
                int iM20461m8 = AbstractC11159l1.m20461m(parcel);
                float fM20456h6 = 0.0f;
                float fM20456h7 = 0.0f;
                Rect rect3 = null;
                String strM20450b10 = null;
                String strM20450b11 = null;
                ArrayList arrayListM20453e5 = null;
                ArrayList arrayListM20453e6 = null;
                while (parcel.dataPosition() < iM20461m8) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            strM20450b10 = AbstractC11159l1.m20450b(parcel, i17);
                            break;
                        case 2:
                            rect3 = (Rect) AbstractC11159l1.m20449a(parcel, i17, Rect.CREATOR);
                            break;
                        case 3:
                            arrayListM20453e5 = AbstractC11159l1.m20453e(parcel, i17, Point.CREATOR);
                            break;
                        case 4:
                            strM20450b11 = AbstractC11159l1.m20450b(parcel, i17);
                            break;
                        case 5:
                            arrayListM20453e6 = AbstractC11159l1.m20453e(parcel, i17, C12653tg.CREATOR);
                            break;
                        case 6:
                            fM20456h6 = AbstractC11159l1.m20456h(parcel, i17);
                            break;
                        case 7:
                            fM20456h7 = AbstractC11159l1.m20456h(parcel, i17);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i17);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m8);
                return new C12671ug(fM20456h6, fM20456h7, rect3, strM20450b10, strM20450b11, arrayListM20453e5, arrayListM20453e6);
            case 8:
                int iM20461m9 = AbstractC11159l1.m20461m(parcel);
                String strM20450b12 = null;
                ArrayList arrayListM20453e7 = null;
                while (parcel.dataPosition() < iM20461m9) {
                    int i18 = parcel.readInt();
                    char c13 = (char) i18;
                    if (c13 == 1) {
                        strM20450b12 = AbstractC11159l1.m20450b(parcel, i18);
                    } else if (c13 != 2) {
                        AbstractC11159l1.m20460l(parcel, i18);
                    } else {
                        arrayListM20453e7 = AbstractC11159l1.m20453e(parcel, i18, C12635sg.CREATOR);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m9);
                return new C12689vg(strM20450b12, arrayListM20453e7);
            case 9:
                int iM20461m10 = AbstractC11159l1.m20461m(parcel);
                boolean zM20455g3 = false;
                int iM20457i8 = 0;
                boolean zM20455g4 = false;
                String strM20450b13 = null;
                String strM20450b14 = null;
                String strM20450b15 = null;
                String strM20450b16 = null;
                while (parcel.dataPosition() < iM20461m10) {
                    int i19 = parcel.readInt();
                    switch ((char) i19) {
                        case 1:
                            strM20450b13 = AbstractC11159l1.m20450b(parcel, i19);
                            break;
                        case 2:
                            strM20450b14 = AbstractC11159l1.m20450b(parcel, i19);
                            break;
                        case 3:
                            strM20450b15 = AbstractC11159l1.m20450b(parcel, i19);
                            break;
                        case 4:
                            zM20455g3 = AbstractC11159l1.m20455g(parcel, i19);
                            break;
                        case 5:
                            iM20457i8 = AbstractC11159l1.m20457i(parcel, i19);
                            break;
                        case 6:
                            strM20450b16 = AbstractC11159l1.m20450b(parcel, i19);
                            break;
                        case 7:
                            zM20455g4 = AbstractC11159l1.m20455g(parcel, i19);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i19);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m10);
                return new C12707wg(strM20450b13, strM20450b14, strM20450b15, zM20455g3, iM20457i8, strM20450b16, zM20455g4);
            default:
                int iM20461m11 = AbstractC11159l1.m20461m(parcel);
                float fM20456h8 = 0.0f;
                float fM20456h9 = 0.0f;
                String strM20450b17 = null;
                Rect rect4 = null;
                ArrayList arrayListM20453e8 = null;
                while (parcel.dataPosition() < iM20461m11) {
                    int i21 = parcel.readInt();
                    char c14 = (char) i21;
                    if (c14 == 1) {
                        strM20450b17 = AbstractC11159l1.m20450b(parcel, i21);
                    } else if (c14 == 2) {
                        rect4 = (Rect) AbstractC11159l1.m20449a(parcel, i21, Rect.CREATOR);
                    } else if (c14 == 3) {
                        arrayListM20453e8 = AbstractC11159l1.m20453e(parcel, i21, Point.CREATOR);
                    } else if (c14 == 4) {
                        fM20456h8 = AbstractC11159l1.m20456h(parcel, i21);
                    } else if (c14 != 5) {
                        AbstractC11159l1.m20460l(parcel, i21);
                    } else {
                        fM20456h9 = AbstractC11159l1.m20456h(parcel, i21);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m11);
                return new C12725xg(strM20450b17, rect4, arrayListM20453e8, fM20456h8, fM20456h9);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        switch (this.f46625a) {
            case 0:
                return new C12298a2[i11];
            case 1:
                return new C12412g8[i11];
            case 2:
                return new C12414ga[i11];
            case 3:
                return new C12738yb[i11];
            case 4:
                return new C12722xd[i11];
            case 5:
                return new C12635sg[i11];
            case 6:
                return new C12653tg[i11];
            case 7:
                return new C12671ug[i11];
            case 8:
                return new C12689vg[i11];
            case 9:
                return new C12707wg[i11];
            default:
                return new C12725xg[i11];
        }
    }
}
