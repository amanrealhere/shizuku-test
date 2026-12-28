package p522w9;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: w9.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10949a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43601a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f43601a) {
            case 0:
                int iM20461m = AbstractC11159l1.m20461m(parcel);
                String strM20450b = null;
                String strM20450b2 = null;
                int iM20457i = 0;
                String strM20450b3 = null;
                while (parcel.dataPosition() < iM20461m) {
                    int i11 = parcel.readInt();
                    char c11 = (char) i11;
                    if (c11 == 2) {
                        iM20457i = AbstractC11159l1.m20457i(parcel, i11);
                    } else if (c11 == 3) {
                        strM20450b = AbstractC11159l1.m20450b(parcel, i11);
                    } else if (c11 == 4) {
                        strM20450b3 = AbstractC11159l1.m20450b(parcel, i11);
                    } else if (c11 != 5) {
                        AbstractC11159l1.m20460l(parcel, i11);
                    } else {
                        strM20450b2 = AbstractC11159l1.m20450b(parcel, i11);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m);
                C11110i8 c11110i8 = new C11110i8();
                c11110i8.f43920a = iM20457i;
                c11110i8.f43921b = strM20450b;
                c11110i8.f43922c = strM20450b3;
                c11110i8.f43923d = strM20450b2;
                return c11110i8;
            case 1:
                int iM20461m2 = AbstractC11159l1.m20461m(parcel);
                double d11 = 0.0d;
                double d12 = 0.0d;
                while (parcel.dataPosition() < iM20461m2) {
                    int i12 = parcel.readInt();
                    char c12 = (char) i12;
                    if (c12 == 2) {
                        AbstractC11159l1.m20463o(parcel, i12, 8);
                        d11 = parcel.readDouble();
                    } else if (c12 != 3) {
                        AbstractC11159l1.m20460l(parcel, i12);
                    } else {
                        AbstractC11159l1.m20463o(parcel, i12, 8);
                        d12 = parcel.readDouble();
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m2);
                C11129j9 c11129j9 = new C11129j9();
                c11129j9.f43955a = d11;
                c11129j9.f43956b = d12;
                return c11129j9;
            case 2:
                int iM20461m3 = AbstractC11159l1.m20461m(parcel);
                String strM20450b4 = null;
                String strM20450b5 = null;
                String strM20450b6 = null;
                String strM20450b7 = null;
                String strM20450b8 = null;
                String strM20450b9 = null;
                String strM20450b10 = null;
                while (parcel.dataPosition() < iM20461m3) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 2:
                            strM20450b4 = AbstractC11159l1.m20450b(parcel, i13);
                            break;
                        case 3:
                            strM20450b5 = AbstractC11159l1.m20450b(parcel, i13);
                            break;
                        case 4:
                            strM20450b6 = AbstractC11159l1.m20450b(parcel, i13);
                            break;
                        case 5:
                            strM20450b7 = AbstractC11159l1.m20450b(parcel, i13);
                            break;
                        case 6:
                            strM20450b8 = AbstractC11159l1.m20450b(parcel, i13);
                            break;
                        case 7:
                            strM20450b9 = AbstractC11159l1.m20450b(parcel, i13);
                            break;
                        case '\b':
                            strM20450b10 = AbstractC11159l1.m20450b(parcel, i13);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i13);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m3);
                C11130ja c11130ja = new C11130ja();
                c11130ja.f43957a = strM20450b4;
                c11130ja.f43958b = strM20450b5;
                c11130ja.f43959c = strM20450b6;
                c11130ja.f43960d = strM20450b7;
                c11130ja.f43961e = strM20450b8;
                c11130ja.f43962f = strM20450b9;
                c11130ja.f43963s = strM20450b10;
                return c11130ja;
            case 3:
                int iM20461m4 = AbstractC11159l1.m20461m(parcel);
                String strM20450b11 = null;
                int iM20457i2 = 0;
                while (parcel.dataPosition() < iM20461m4) {
                    int i14 = parcel.readInt();
                    char c13 = (char) i14;
                    if (c13 == 2) {
                        iM20457i2 = AbstractC11159l1.m20457i(parcel, i14);
                    } else if (c13 != 3) {
                        AbstractC11159l1.m20460l(parcel, i14);
                    } else {
                        strM20450b11 = AbstractC11159l1.m20450b(parcel, i14);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m4);
                C11113ib c11113ib = new C11113ib();
                c11113ib.f43925a = iM20457i2;
                c11113ib.f43926b = strM20450b11;
                return c11113ib;
            case 4:
                int iM20461m5 = AbstractC11159l1.m20461m(parcel);
                String strM20450b12 = null;
                String strM20450b13 = null;
                while (parcel.dataPosition() < iM20461m5) {
                    int i15 = parcel.readInt();
                    char c14 = (char) i15;
                    if (c14 == 2) {
                        strM20450b12 = AbstractC11159l1.m20450b(parcel, i15);
                    } else if (c14 != 3) {
                        AbstractC11159l1.m20460l(parcel, i15);
                    } else {
                        strM20450b13 = AbstractC11159l1.m20450b(parcel, i15);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m5);
                C11038ec c11038ec = new C11038ec();
                c11038ec.f43811a = strM20450b12;
                c11038ec.f43812b = strM20450b13;
                return c11038ec;
            case 5:
                int iM20461m6 = AbstractC11159l1.m20461m(parcel);
                String strM20450b14 = null;
                String strM20450b15 = null;
                while (parcel.dataPosition() < iM20461m6) {
                    int i16 = parcel.readInt();
                    char c15 = (char) i16;
                    if (c15 == 2) {
                        strM20450b14 = AbstractC11159l1.m20450b(parcel, i16);
                    } else if (c15 != 3) {
                        AbstractC11159l1.m20460l(parcel, i16);
                    } else {
                        strM20450b15 = AbstractC11159l1.m20450b(parcel, i16);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m6);
                C11429zc c11429zc = new C11429zc();
                c11429zc.f44321a = strM20450b14;
                c11429zc.f44322b = strM20450b15;
                return c11429zc;
            case 6:
                int iM20461m7 = AbstractC11159l1.m20461m(parcel);
                int iM20457i3 = 0;
                String strM20450b16 = null;
                String strM20450b17 = null;
                while (parcel.dataPosition() < iM20461m7) {
                    int i17 = parcel.readInt();
                    char c16 = (char) i17;
                    if (c16 == 2) {
                        strM20450b16 = AbstractC11159l1.m20450b(parcel, i17);
                    } else if (c16 == 3) {
                        strM20450b17 = AbstractC11159l1.m20450b(parcel, i17);
                    } else if (c16 != 4) {
                        AbstractC11159l1.m20460l(parcel, i17);
                    } else {
                        iM20457i3 = AbstractC11159l1.m20457i(parcel, i17);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m7);
                C11412yd c11412yd = new C11412yd();
                c11412yd.f44305a = strM20450b16;
                c11412yd.f44306b = strM20450b17;
                c11412yd.f44307c = iM20457i3;
                return c11412yd;
            case 7:
                int iM20461m8 = AbstractC11159l1.m20461m(parcel);
                int iM20457i4 = 0;
                boolean zM20455g = false;
                while (parcel.dataPosition() < iM20461m8) {
                    int i18 = parcel.readInt();
                    char c17 = (char) i18;
                    if (c17 == 2) {
                        iM20457i4 = AbstractC11159l1.m20457i(parcel, i18);
                    } else if (c17 != 3) {
                        AbstractC11159l1.m20460l(parcel, i18);
                    } else {
                        zM20455g = AbstractC11159l1.m20455g(parcel, i18);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m8);
                C10968b c10968b = new C10968b();
                c10968b.f43617a = iM20457i4;
                c10968b.f43618b = zM20455g;
                return c10968b;
            case 8:
                int iM20461m9 = AbstractC11159l1.m20461m(parcel);
                int iM20457i5 = 0;
                int iM20457i6 = 0;
                int iM20457i7 = 0;
                int iM20457i8 = 0;
                long jM20458j = 0;
                while (parcel.dataPosition() < iM20461m9) {
                    int i19 = parcel.readInt();
                    char c18 = (char) i19;
                    if (c18 == 2) {
                        iM20457i5 = AbstractC11159l1.m20457i(parcel, i19);
                    } else if (c18 == 3) {
                        iM20457i6 = AbstractC11159l1.m20457i(parcel, i19);
                    } else if (c18 == 4) {
                        iM20457i7 = AbstractC11159l1.m20457i(parcel, i19);
                    } else if (c18 == 5) {
                        jM20458j = AbstractC11159l1.m20458j(parcel, i19);
                    } else if (c18 != 6) {
                        AbstractC11159l1.m20460l(parcel, i19);
                    } else {
                        iM20457i8 = AbstractC11159l1.m20457i(parcel, i19);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m9);
                return new C11063g(iM20457i5, iM20457i6, iM20457i7, jM20458j, iM20457i8);
            case 9:
                int iM20461m10 = AbstractC11159l1.m20461m(parcel);
                String[] strArrM20451c = null;
                int iM20457i9 = 0;
                while (parcel.dataPosition() < iM20461m10) {
                    int i21 = parcel.readInt();
                    char c19 = (char) i21;
                    if (c19 == 2) {
                        iM20457i9 = AbstractC11159l1.m20457i(parcel, i21);
                    } else if (c19 != 3) {
                        AbstractC11159l1.m20460l(parcel, i21);
                    } else {
                        strArrM20451c = AbstractC11159l1.m20451c(parcel, i21);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m10);
                C11010d3 c11010d3 = new C11010d3();
                c11010d3.f43779a = iM20457i9;
                c11010d3.f43780b = strArrM20451c;
                return c11010d3;
            case 10:
                int iM20461m11 = AbstractC11159l1.m20461m(parcel);
                double d13 = 0.0d;
                int iM20457i10 = 0;
                int iM20457i11 = 0;
                boolean zM20455g2 = false;
                byte[] bArr = null;
                String strM20450b18 = null;
                String strM20450b19 = null;
                Point[] pointArr = null;
                C11110i8 c11110i9 = null;
                C11113ib c11113ib2 = null;
                C11038ec c11038ec2 = null;
                C11412yd c11412yd2 = null;
                C11129j9 c11129j10 = null;
                C11429zc c11429zc2 = null;
                C11050f5 c11050f5 = null;
                C11070g6 c11070g6 = null;
                C11090h7 c11090h7 = null;
                while (parcel.dataPosition() < iM20461m11) {
                    int i22 = parcel.readInt();
                    C11412yd c11412yd3 = c11412yd2;
                    switch ((char) i22) {
                        case 2:
                            iM20457i10 = AbstractC11159l1.m20457i(parcel, i22);
                            break;
                        case 3:
                            strM20450b18 = AbstractC11159l1.m20450b(parcel, i22);
                            break;
                        case 4:
                            strM20450b19 = AbstractC11159l1.m20450b(parcel, i22);
                            break;
                        case 5:
                            iM20457i11 = AbstractC11159l1.m20457i(parcel, i22);
                            break;
                        case 6:
                            pointArr = (Point[]) AbstractC11159l1.m20452d(parcel, i22, Point.CREATOR);
                            break;
                        case 7:
                            c11110i9 = (C11110i8) AbstractC11159l1.m20449a(parcel, i22, C11110i8.CREATOR);
                            break;
                        case '\b':
                            c11113ib2 = (C11113ib) AbstractC11159l1.m20449a(parcel, i22, C11113ib.CREATOR);
                            break;
                        case '\t':
                            c11038ec2 = (C11038ec) AbstractC11159l1.m20449a(parcel, i22, C11038ec.CREATOR);
                            break;
                        case '\n':
                            c11412yd2 = (C11412yd) AbstractC11159l1.m20449a(parcel, i22, C11412yd.CREATOR);
                            continue;
                        case 11:
                            c11429zc2 = (C11429zc) AbstractC11159l1.m20449a(parcel, i22, C11429zc.CREATOR);
                            break;
                        case '\f':
                            c11129j10 = (C11129j9) AbstractC11159l1.m20449a(parcel, i22, C11129j9.CREATOR);
                            break;
                        case '\r':
                            c11050f5 = (C11050f5) AbstractC11159l1.m20449a(parcel, i22, C11050f5.CREATOR);
                            break;
                        case 14:
                            c11070g6 = (C11070g6) AbstractC11159l1.m20449a(parcel, i22, C11070g6.CREATOR);
                            break;
                        case 15:
                            c11090h7 = (C11090h7) AbstractC11159l1.m20449a(parcel, i22, C11090h7.CREATOR);
                            break;
                        case 16:
                            int iM20459k = AbstractC11159l1.m20459k(parcel, i22);
                            int iDataPosition = parcel.dataPosition();
                            if (iM20459k != 0) {
                                byte[] bArrCreateByteArray = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition + iM20459k);
                                bArr = bArrCreateByteArray;
                            } else {
                                bArr = null;
                            }
                            break;
                        case 17:
                            zM20455g2 = AbstractC11159l1.m20455g(parcel, i22);
                            break;
                        case 18:
                            AbstractC11159l1.m20463o(parcel, i22, 8);
                            d13 = parcel.readDouble();
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i22);
                            break;
                    }
                    c11412yd2 = c11412yd3;
                }
                AbstractC11159l1.m20454f(parcel, iM20461m11);
                C11431ze c11431ze = new C11431ze();
                c11431ze.f44331a = iM20457i10;
                c11431ze.f44332b = strM20450b18;
                c11431ze.f44327V1 = bArr;
                c11431ze.f44333c = strM20450b19;
                c11431ze.f44334d = iM20457i11;
                c11431ze.f44335e = pointArr;
                c11431ze.f44337h2 = zM20455g2;
                c11431ze.f44338i2 = d13;
                c11431ze.f44336f = c11110i9;
                c11431ze.f44339s = c11113ib2;
                c11431ze.f44323H = c11038ec2;
                c11431ze.f44324L = c11412yd2;
                c11431ze.f44325M = c11429zc2;
                c11431ze.f44326Q = c11129j10;
                c11431ze.f44328X = c11050f5;
                c11431ze.f44329Y = c11070g6;
                c11431ze.f44330Z = c11090h7;
                return c11431ze;
            case 11:
                int iM20461m12 = AbstractC11159l1.m20461m(parcel);
                String strM20450b20 = null;
                int iM20457i12 = 0;
                int iM20457i13 = 0;
                int iM20457i14 = 0;
                int iM20457i15 = 0;
                int iM20457i16 = 0;
                int iM20457i17 = 0;
                boolean zM20455g3 = false;
                while (parcel.dataPosition() < iM20461m12) {
                    int i23 = parcel.readInt();
                    switch ((char) i23) {
                        case 2:
                            iM20457i12 = AbstractC11159l1.m20457i(parcel, i23);
                            break;
                        case 3:
                            iM20457i13 = AbstractC11159l1.m20457i(parcel, i23);
                            break;
                        case 4:
                            iM20457i14 = AbstractC11159l1.m20457i(parcel, i23);
                            break;
                        case 5:
                            iM20457i15 = AbstractC11159l1.m20457i(parcel, i23);
                            break;
                        case 6:
                            iM20457i16 = AbstractC11159l1.m20457i(parcel, i23);
                            break;
                        case 7:
                            iM20457i17 = AbstractC11159l1.m20457i(parcel, i23);
                            break;
                        case '\b':
                            zM20455g3 = AbstractC11159l1.m20455g(parcel, i23);
                            break;
                        case '\t':
                            strM20450b20 = AbstractC11159l1.m20450b(parcel, i23);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i23);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m12);
                C11030e4 c11030e4 = new C11030e4();
                c11030e4.f43798a = iM20457i12;
                c11030e4.f43799b = iM20457i13;
                c11030e4.f43800c = iM20457i14;
                c11030e4.f43801d = iM20457i15;
                c11030e4.f43802e = iM20457i16;
                c11030e4.f43803f = iM20457i17;
                c11030e4.f43804s = zM20455g3;
                c11030e4.f43797H = strM20450b20;
                return c11030e4;
            case 12:
                int iM20461m13 = AbstractC11159l1.m20461m(parcel);
                String strM20450b21 = null;
                String strM20450b22 = null;
                String strM20450b23 = null;
                String strM20450b24 = null;
                String strM20450b25 = null;
                C11030e4 c11030e5 = null;
                C11030e4 c11030e6 = null;
                while (parcel.dataPosition() < iM20461m13) {
                    int i24 = parcel.readInt();
                    switch ((char) i24) {
                        case 2:
                            strM20450b21 = AbstractC11159l1.m20450b(parcel, i24);
                            break;
                        case 3:
                            strM20450b22 = AbstractC11159l1.m20450b(parcel, i24);
                            break;
                        case 4:
                            strM20450b23 = AbstractC11159l1.m20450b(parcel, i24);
                            break;
                        case 5:
                            strM20450b24 = AbstractC11159l1.m20450b(parcel, i24);
                            break;
                        case 6:
                            strM20450b25 = AbstractC11159l1.m20450b(parcel, i24);
                            break;
                        case 7:
                            c11030e5 = (C11030e4) AbstractC11159l1.m20449a(parcel, i24, C11030e4.CREATOR);
                            break;
                        case '\b':
                            c11030e6 = (C11030e4) AbstractC11159l1.m20449a(parcel, i24, C11030e4.CREATOR);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i24);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m13);
                C11050f5 c11050f6 = new C11050f5();
                c11050f6.f43825a = strM20450b21;
                c11050f6.f43826b = strM20450b22;
                c11050f6.f43827c = strM20450b23;
                c11050f6.f43828d = strM20450b24;
                c11050f6.f43829e = strM20450b25;
                c11050f6.f43830f = c11030e5;
                c11050f6.f43831s = c11030e6;
                return c11050f6;
            case 13:
                int iM20461m14 = AbstractC11159l1.m20461m(parcel);
                String[] strArrM20451c2 = null;
                int iM20457i18 = 0;
                while (parcel.dataPosition() < iM20461m14) {
                    int i25 = parcel.readInt();
                    char c21 = (char) i25;
                    if (c21 == 1) {
                        iM20457i18 = AbstractC11159l1.m20457i(parcel, i25);
                    } else if (c21 != 2) {
                        AbstractC11159l1.m20460l(parcel, i25);
                    } else {
                        strArrM20451c2 = AbstractC11159l1.m20451c(parcel, i25);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m14);
                return new C10986bh(strArrM20451c2, iM20457i18);
            case 14:
                int iM20461m15 = AbstractC11159l1.m20461m(parcel);
                C11130ja c11130ja2 = null;
                String strM20450b26 = null;
                String strM20450b27 = null;
                C11113ib[] c11113ibArr = null;
                C11110i8[] c11110i8Arr = null;
                String[] strArrM20451c3 = null;
                C11010d3[] c11010d3Arr = null;
                while (parcel.dataPosition() < iM20461m15) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 2:
                            c11130ja2 = (C11130ja) AbstractC11159l1.m20449a(parcel, i26, C11130ja.CREATOR);
                            break;
                        case 3:
                            strM20450b26 = AbstractC11159l1.m20450b(parcel, i26);
                            break;
                        case 4:
                            strM20450b27 = AbstractC11159l1.m20450b(parcel, i26);
                            break;
                        case 5:
                            c11113ibArr = (C11113ib[]) AbstractC11159l1.m20452d(parcel, i26, C11113ib.CREATOR);
                            break;
                        case 6:
                            c11110i8Arr = (C11110i8[]) AbstractC11159l1.m20452d(parcel, i26, C11110i8.CREATOR);
                            break;
                        case 7:
                            strArrM20451c3 = AbstractC11159l1.m20451c(parcel, i26);
                            break;
                        case '\b':
                            c11010d3Arr = (C11010d3[]) AbstractC11159l1.m20452d(parcel, i26, C11010d3.CREATOR);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i26);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m15);
                C11070g6 c11070g7 = new C11070g6();
                c11070g7.f43866a = c11130ja2;
                c11070g7.f43867b = strM20450b26;
                c11070g7.f43868c = strM20450b27;
                c11070g7.f43869d = c11113ibArr;
                c11070g7.f43870e = c11110i8Arr;
                c11070g7.f43871f = strArrM20451c3;
                c11070g7.f43872s = c11010d3Arr;
                return c11070g7;
            case 15:
                int iM20461m16 = AbstractC11159l1.m20461m(parcel);
                String strM20450b28 = null;
                String strM20450b29 = null;
                byte[] bArrCreateByteArray2 = null;
                Point[] pointArr2 = null;
                C11081gh c11081gh = null;
                C11137jh c11137jh = null;
                C11156kh c11156kh = null;
                C11194mh c11194mh = null;
                C11175lh c11175lh = null;
                C11100hh c11100hh = null;
                C11024dh c11024dh = null;
                C11043eh c11043eh = null;
                C11062fh c11062fh = null;
                int iM20457i19 = 0;
                int iM20457i20 = 0;
                while (parcel.dataPosition() < iM20461m16) {
                    int i27 = parcel.readInt();
                    switch ((char) i27) {
                        case 1:
                            iM20457i19 = AbstractC11159l1.m20457i(parcel, i27);
                            break;
                        case 2:
                            strM20450b28 = AbstractC11159l1.m20450b(parcel, i27);
                            break;
                        case 3:
                            strM20450b29 = AbstractC11159l1.m20450b(parcel, i27);
                            break;
                        case 4:
                            int iM20459k2 = AbstractC11159l1.m20459k(parcel, i27);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iM20459k2 != 0) {
                                bArrCreateByteArray2 = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition2 + iM20459k2);
                            } else {
                                bArrCreateByteArray2 = null;
                            }
                            break;
                        case 5:
                            pointArr2 = (Point[]) AbstractC11159l1.m20452d(parcel, i27, Point.CREATOR);
                            break;
                        case 6:
                            iM20457i20 = AbstractC11159l1.m20457i(parcel, i27);
                            break;
                        case 7:
                            c11081gh = (C11081gh) AbstractC11159l1.m20449a(parcel, i27, C11081gh.CREATOR);
                            break;
                        case '\b':
                            c11137jh = (C11137jh) AbstractC11159l1.m20449a(parcel, i27, C11137jh.CREATOR);
                            break;
                        case '\t':
                            c11156kh = (C11156kh) AbstractC11159l1.m20449a(parcel, i27, C11156kh.CREATOR);
                            break;
                        case '\n':
                            c11194mh = (C11194mh) AbstractC11159l1.m20449a(parcel, i27, C11194mh.CREATOR);
                            break;
                        case 11:
                            c11175lh = (C11175lh) AbstractC11159l1.m20449a(parcel, i27, C11175lh.CREATOR);
                            break;
                        case '\f':
                            c11100hh = (C11100hh) AbstractC11159l1.m20449a(parcel, i27, C11100hh.CREATOR);
                            break;
                        case '\r':
                            c11024dh = (C11024dh) AbstractC11159l1.m20449a(parcel, i27, C11024dh.CREATOR);
                            break;
                        case 14:
                            c11043eh = (C11043eh) AbstractC11159l1.m20449a(parcel, i27, C11043eh.CREATOR);
                            break;
                        case 15:
                            c11062fh = (C11062fh) AbstractC11159l1.m20449a(parcel, i27, C11062fh.CREATOR);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i27);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m16);
                return new C11213nh(iM20457i19, strM20450b28, strM20450b29, bArrCreateByteArray2, pointArr2, iM20457i20, c11081gh, c11137jh, c11156kh, c11194mh, c11175lh, c11100hh, c11024dh, c11043eh, c11062fh);
            case 16:
                int iM20461m17 = AbstractC11159l1.m20461m(parcel);
                String strM20450b30 = null;
                int iM20457i21 = 0;
                int iM20457i22 = 0;
                int iM20457i23 = 0;
                int iM20457i24 = 0;
                int iM20457i25 = 0;
                int iM20457i26 = 0;
                boolean zM20455g4 = false;
                while (parcel.dataPosition() < iM20461m17) {
                    int i28 = parcel.readInt();
                    switch ((char) i28) {
                        case 1:
                            iM20457i21 = AbstractC11159l1.m20457i(parcel, i28);
                            break;
                        case 2:
                            iM20457i22 = AbstractC11159l1.m20457i(parcel, i28);
                            break;
                        case 3:
                            iM20457i23 = AbstractC11159l1.m20457i(parcel, i28);
                            break;
                        case 4:
                            iM20457i24 = AbstractC11159l1.m20457i(parcel, i28);
                            break;
                        case 5:
                            iM20457i25 = AbstractC11159l1.m20457i(parcel, i28);
                            break;
                        case 6:
                            iM20457i26 = AbstractC11159l1.m20457i(parcel, i28);
                            break;
                        case 7:
                            zM20455g4 = AbstractC11159l1.m20455g(parcel, i28);
                            break;
                        case '\b':
                            strM20450b30 = AbstractC11159l1.m20450b(parcel, i28);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i28);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m17);
                return new C11005ch(iM20457i21, iM20457i22, iM20457i23, iM20457i24, iM20457i25, iM20457i26, zM20455g4, strM20450b30);
            case 17:
                int iM20461m18 = AbstractC11159l1.m20461m(parcel);
                String strM20450b31 = null;
                String strM20450b32 = null;
                String strM20450b33 = null;
                String strM20450b34 = null;
                String strM20450b35 = null;
                C11005ch c11005ch = null;
                C11005ch c11005ch2 = null;
                while (parcel.dataPosition() < iM20461m18) {
                    int i29 = parcel.readInt();
                    switch ((char) i29) {
                        case 1:
                            strM20450b31 = AbstractC11159l1.m20450b(parcel, i29);
                            break;
                        case 2:
                            strM20450b32 = AbstractC11159l1.m20450b(parcel, i29);
                            break;
                        case 3:
                            strM20450b33 = AbstractC11159l1.m20450b(parcel, i29);
                            break;
                        case 4:
                            strM20450b34 = AbstractC11159l1.m20450b(parcel, i29);
                            break;
                        case 5:
                            strM20450b35 = AbstractC11159l1.m20450b(parcel, i29);
                            break;
                        case 6:
                            c11005ch = (C11005ch) AbstractC11159l1.m20449a(parcel, i29, C11005ch.CREATOR);
                            break;
                        case 7:
                            c11005ch2 = (C11005ch) AbstractC11159l1.m20449a(parcel, i29, C11005ch.CREATOR);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i29);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m18);
                return new C11024dh(strM20450b31, strM20450b32, strM20450b33, strM20450b34, strM20450b35, c11005ch, c11005ch2);
            case 18:
                int iM20461m19 = AbstractC11159l1.m20461m(parcel);
                C11118ih c11118ih = null;
                String strM20450b36 = null;
                String strM20450b37 = null;
                C11137jh[] c11137jhArr = null;
                C11081gh[] c11081ghArr = null;
                String[] strArrM20451c4 = null;
                C10986bh[] c10986bhArr = null;
                while (parcel.dataPosition() < iM20461m19) {
                    int i31 = parcel.readInt();
                    switch ((char) i31) {
                        case 1:
                            c11118ih = (C11118ih) AbstractC11159l1.m20449a(parcel, i31, C11118ih.CREATOR);
                            break;
                        case 2:
                            strM20450b36 = AbstractC11159l1.m20450b(parcel, i31);
                            break;
                        case 3:
                            strM20450b37 = AbstractC11159l1.m20450b(parcel, i31);
                            break;
                        case 4:
                            c11137jhArr = (C11137jh[]) AbstractC11159l1.m20452d(parcel, i31, C11137jh.CREATOR);
                            break;
                        case 5:
                            c11081ghArr = (C11081gh[]) AbstractC11159l1.m20452d(parcel, i31, C11081gh.CREATOR);
                            break;
                        case 6:
                            strArrM20451c4 = AbstractC11159l1.m20451c(parcel, i31);
                            break;
                        case 7:
                            c10986bhArr = (C10986bh[]) AbstractC11159l1.m20452d(parcel, i31, C10986bh.CREATOR);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i31);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m19);
                return new C11043eh(c11118ih, strM20450b36, strM20450b37, c11137jhArr, c11081ghArr, strArrM20451c4, c10986bhArr);
            case 19:
                int iM20461m20 = AbstractC11159l1.m20461m(parcel);
                String strM20450b38 = null;
                String strM20450b39 = null;
                String strM20450b40 = null;
                String strM20450b41 = null;
                String strM20450b42 = null;
                String strM20450b43 = null;
                String strM20450b44 = null;
                String strM20450b45 = null;
                String strM20450b46 = null;
                String strM20450b47 = null;
                String strM20450b48 = null;
                String strM20450b49 = null;
                String strM20450b50 = null;
                String strM20450b51 = null;
                while (parcel.dataPosition() < iM20461m20) {
                    int i32 = parcel.readInt();
                    switch ((char) i32) {
                        case 1:
                            strM20450b38 = AbstractC11159l1.m20450b(parcel, i32);
                            break;
                        case 2:
                            strM20450b39 = AbstractC11159l1.m20450b(parcel, i32);
                            break;
                        case 3:
                            strM20450b40 = AbstractC11159l1.m20450b(parcel, i32);
                            break;
                        case 4:
                            strM20450b41 = AbstractC11159l1.m20450b(parcel, i32);
                            break;
                        case 5:
                            strM20450b42 = AbstractC11159l1.m20450b(parcel, i32);
                            break;
                        case 6:
                            strM20450b43 = AbstractC11159l1.m20450b(parcel, i32);
                            break;
                        case 7:
                            strM20450b44 = AbstractC11159l1.m20450b(parcel, i32);
                            break;
                        case '\b':
                            strM20450b45 = AbstractC11159l1.m20450b(parcel, i32);
                            break;
                        case '\t':
                            strM20450b46 = AbstractC11159l1.m20450b(parcel, i32);
                            break;
                        case '\n':
                            strM20450b47 = AbstractC11159l1.m20450b(parcel, i32);
                            break;
                        case 11:
                            strM20450b48 = AbstractC11159l1.m20450b(parcel, i32);
                            break;
                        case '\f':
                            strM20450b49 = AbstractC11159l1.m20450b(parcel, i32);
                            break;
                        case '\r':
                            strM20450b50 = AbstractC11159l1.m20450b(parcel, i32);
                            break;
                        case 14:
                            strM20450b51 = AbstractC11159l1.m20450b(parcel, i32);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i32);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m20);
                return new C11062fh(strM20450b38, strM20450b39, strM20450b40, strM20450b41, strM20450b42, strM20450b43, strM20450b44, strM20450b45, strM20450b46, strM20450b47, strM20450b48, strM20450b49, strM20450b50, strM20450b51);
            case 20:
                int iM20461m21 = AbstractC11159l1.m20461m(parcel);
                String strM20450b52 = null;
                String strM20450b53 = null;
                int iM20457i27 = 0;
                String strM20450b54 = null;
                while (parcel.dataPosition() < iM20461m21) {
                    int i33 = parcel.readInt();
                    char c22 = (char) i33;
                    if (c22 == 1) {
                        iM20457i27 = AbstractC11159l1.m20457i(parcel, i33);
                    } else if (c22 == 2) {
                        strM20450b52 = AbstractC11159l1.m20450b(parcel, i33);
                    } else if (c22 == 3) {
                        strM20450b54 = AbstractC11159l1.m20450b(parcel, i33);
                    } else if (c22 != 4) {
                        AbstractC11159l1.m20460l(parcel, i33);
                    } else {
                        strM20450b53 = AbstractC11159l1.m20450b(parcel, i33);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m21);
                return new C11081gh(iM20457i27, strM20450b52, strM20450b54, strM20450b53);
            case 21:
                int iM20461m22 = AbstractC11159l1.m20461m(parcel);
                double d14 = 0.0d;
                double d15 = 0.0d;
                while (parcel.dataPosition() < iM20461m22) {
                    int i34 = parcel.readInt();
                    char c23 = (char) i34;
                    if (c23 == 1) {
                        AbstractC11159l1.m20463o(parcel, i34, 8);
                        d14 = parcel.readDouble();
                    } else if (c23 != 2) {
                        AbstractC11159l1.m20460l(parcel, i34);
                    } else {
                        AbstractC11159l1.m20463o(parcel, i34, 8);
                        d15 = parcel.readDouble();
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m22);
                return new C11100hh(d14, d15);
            case 22:
                int iM20461m23 = AbstractC11159l1.m20461m(parcel);
                String strM20450b55 = null;
                String strM20450b56 = null;
                String strM20450b57 = null;
                String strM20450b58 = null;
                String strM20450b59 = null;
                String strM20450b60 = null;
                String strM20450b61 = null;
                while (parcel.dataPosition() < iM20461m23) {
                    int i35 = parcel.readInt();
                    switch ((char) i35) {
                        case 1:
                            strM20450b55 = AbstractC11159l1.m20450b(parcel, i35);
                            break;
                        case 2:
                            strM20450b56 = AbstractC11159l1.m20450b(parcel, i35);
                            break;
                        case 3:
                            strM20450b57 = AbstractC11159l1.m20450b(parcel, i35);
                            break;
                        case 4:
                            strM20450b58 = AbstractC11159l1.m20450b(parcel, i35);
                            break;
                        case 5:
                            strM20450b59 = AbstractC11159l1.m20450b(parcel, i35);
                            break;
                        case 6:
                            strM20450b60 = AbstractC11159l1.m20450b(parcel, i35);
                            break;
                        case 7:
                            strM20450b61 = AbstractC11159l1.m20450b(parcel, i35);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i35);
                            break;
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m23);
                return new C11118ih(strM20450b55, strM20450b56, strM20450b57, strM20450b58, strM20450b59, strM20450b60, strM20450b61);
            case 23:
                int iM20461m24 = AbstractC11159l1.m20461m(parcel);
                String strM20450b62 = null;
                int iM20457i28 = 0;
                while (parcel.dataPosition() < iM20461m24) {
                    int i36 = parcel.readInt();
                    char c24 = (char) i36;
                    if (c24 == 1) {
                        iM20457i28 = AbstractC11159l1.m20457i(parcel, i36);
                    } else if (c24 != 2) {
                        AbstractC11159l1.m20460l(parcel, i36);
                    } else {
                        strM20450b62 = AbstractC11159l1.m20450b(parcel, i36);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m24);
                return new C11137jh(iM20457i28, strM20450b62);
            case 24:
                int iM20461m25 = AbstractC11159l1.m20461m(parcel);
                String strM20450b63 = null;
                String strM20450b64 = null;
                while (parcel.dataPosition() < iM20461m25) {
                    int i37 = parcel.readInt();
                    char c25 = (char) i37;
                    if (c25 == 1) {
                        strM20450b63 = AbstractC11159l1.m20450b(parcel, i37);
                    } else if (c25 != 2) {
                        AbstractC11159l1.m20460l(parcel, i37);
                    } else {
                        strM20450b64 = AbstractC11159l1.m20450b(parcel, i37);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m25);
                return new C11156kh(strM20450b63, strM20450b64);
            case 25:
                int iM20461m26 = AbstractC11159l1.m20461m(parcel);
                String strM20450b65 = null;
                String strM20450b66 = null;
                while (parcel.dataPosition() < iM20461m26) {
                    int i38 = parcel.readInt();
                    char c26 = (char) i38;
                    if (c26 == 1) {
                        strM20450b65 = AbstractC11159l1.m20450b(parcel, i38);
                    } else if (c26 != 2) {
                        AbstractC11159l1.m20460l(parcel, i38);
                    } else {
                        strM20450b66 = AbstractC11159l1.m20450b(parcel, i38);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m26);
                return new C11175lh(strM20450b65, strM20450b66);
            case 26:
                int iM20461m27 = AbstractC11159l1.m20461m(parcel);
                int iM20457i29 = 0;
                String strM20450b67 = null;
                String strM20450b68 = null;
                while (parcel.dataPosition() < iM20461m27) {
                    int i39 = parcel.readInt();
                    char c27 = (char) i39;
                    if (c27 == 1) {
                        strM20450b67 = AbstractC11159l1.m20450b(parcel, i39);
                    } else if (c27 == 2) {
                        strM20450b68 = AbstractC11159l1.m20450b(parcel, i39);
                    } else if (c27 != 3) {
                        AbstractC11159l1.m20460l(parcel, i39);
                    } else {
                        iM20457i29 = AbstractC11159l1.m20457i(parcel, i39);
                    }
                }
                AbstractC11159l1.m20454f(parcel, iM20461m27);
                return new C11194mh(strM20450b67, strM20450b68, iM20457i29);
            default:
                int iM20461m28 = AbstractC11159l1.m20461m(parcel);
                String strM20450b69 = null;
                String strM20450b70 = null;
                String strM20450b71 = null;
                String strM20450b72 = null;
                String strM20450b73 = null;
                String strM20450b74 = null;
                String strM20450b75 = null;
                String strM20450b76 = null;
                String strM20450b77 = null;
                String strM20450b78 = null;
                String strM20450b79 = null;
                String strM20450b80 = null;
                String strM20450b81 = null;
                String strM20450b82 = null;
                while (parcel.dataPosition() < iM20461m28) {
                    int i41 = parcel.readInt();
                    String str = strM20450b82;
                    switch ((char) i41) {
                        case 2:
                            strM20450b69 = AbstractC11159l1.m20450b(parcel, i41);
                            break;
                        case 3:
                            strM20450b71 = AbstractC11159l1.m20450b(parcel, i41);
                            break;
                        case 4:
                            strM20450b72 = AbstractC11159l1.m20450b(parcel, i41);
                            break;
                        case 5:
                            strM20450b73 = AbstractC11159l1.m20450b(parcel, i41);
                            break;
                        case 6:
                            strM20450b74 = AbstractC11159l1.m20450b(parcel, i41);
                            break;
                        case 7:
                            strM20450b75 = AbstractC11159l1.m20450b(parcel, i41);
                            break;
                        case '\b':
                            strM20450b76 = AbstractC11159l1.m20450b(parcel, i41);
                            break;
                        case '\t':
                            strM20450b77 = AbstractC11159l1.m20450b(parcel, i41);
                            break;
                        case '\n':
                            strM20450b78 = AbstractC11159l1.m20450b(parcel, i41);
                            break;
                        case 11:
                            strM20450b79 = AbstractC11159l1.m20450b(parcel, i41);
                            break;
                        case '\f':
                            strM20450b80 = AbstractC11159l1.m20450b(parcel, i41);
                            break;
                        case '\r':
                            strM20450b81 = AbstractC11159l1.m20450b(parcel, i41);
                            break;
                        case 14:
                            strM20450b82 = AbstractC11159l1.m20450b(parcel, i41);
                            continue;
                        case 15:
                            strM20450b70 = AbstractC11159l1.m20450b(parcel, i41);
                            break;
                        default:
                            AbstractC11159l1.m20460l(parcel, i41);
                            break;
                    }
                    strM20450b82 = str;
                }
                AbstractC11159l1.m20454f(parcel, iM20461m28);
                C11090h7 c11090h8 = new C11090h7();
                c11090h8.f43897a = strM20450b69;
                c11090h8.f43898b = strM20450b71;
                c11090h8.f43899c = strM20450b72;
                c11090h8.f43900d = strM20450b73;
                c11090h8.f43901e = strM20450b74;
                c11090h8.f43902f = strM20450b75;
                c11090h8.f43903s = strM20450b76;
                c11090h8.f43890H = strM20450b77;
                c11090h8.f43891L = strM20450b78;
                c11090h8.f43892M = strM20450b79;
                c11090h8.f43893Q = strM20450b80;
                c11090h8.f43894X = strM20450b81;
                c11090h8.f43895Y = strM20450b82;
                c11090h8.f43896Z = strM20450b70;
                return c11090h8;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        switch (this.f43601a) {
            case 0:
                return new C11110i8[i11];
            case 1:
                return new C11129j9[i11];
            case 2:
                return new C11130ja[i11];
            case 3:
                return new C11113ib[i11];
            case 4:
                return new C11038ec[i11];
            case 5:
                return new C11429zc[i11];
            case 6:
                return new C11412yd[i11];
            case 7:
                return new C10968b[i11];
            case 8:
                return new C11063g[i11];
            case 9:
                return new C11010d3[i11];
            case 10:
                return new C11431ze[i11];
            case 11:
                return new C11030e4[i11];
            case 12:
                return new C11050f5[i11];
            case 13:
                return new C10986bh[i11];
            case 14:
                return new C11070g6[i11];
            case 15:
                return new C11213nh[i11];
            case 16:
                return new C11005ch[i11];
            case 17:
                return new C11024dh[i11];
            case 18:
                return new C11043eh[i11];
            case 19:
                return new C11062fh[i11];
            case 20:
                return new C11081gh[i11];
            case 21:
                return new C11100hh[i11];
            case 22:
                return new C11118ih[i11];
            case 23:
                return new C11137jh[i11];
            case 24:
                return new C11156kh[i11];
            case 25:
                return new C11175lh[i11];
            case 26:
                return new C11194mh[i11];
            default:
                return new C11090h7[i11];
        }
    }
}
