package p227iz;

import com.samsung.android.sdk.cover.ScoverState;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.logging.Logger;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7327j;
import p004a3.AbstractC0073a;
import p115e8.C4204a;
import p253jz.AbstractC6247b;
import p522w9.AbstractC11287rf;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: iz.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5901b {
    static {
        new C4204a();
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m13491a(byte[] a11, int i11, int i12, byte[] b9, int i13) {
        AbstractC6405j.m14278f(a11, "a");
        AbstractC6405j.m14278f(b9, "b");
        for (int i14 = 0; i14 < i13; i14++) {
            if (a11[i14 + i11] != b9[i14 + i12]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final C5917r m13492b(InterfaceC5922w interfaceC5922w) {
        AbstractC6405j.m14278f(interfaceC5922w, "<this>");
        return new C5917r(interfaceC5922w);
    }

    /* JADX INFO: renamed from: c */
    public static void m13493c(long j11, C5906g c5906g, int i11, ArrayList arrayList, int i12, int i13, ArrayList arrayList2) {
        int i14;
        int i15;
        ArrayList arrayList3;
        long j12;
        int i16;
        int i17 = i11;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i12 >= i13) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i18 = i12; i18 < i13; i18++) {
            if (((C5909j) arrayList4.get(i18)).mo13546c() < i17) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        C5909j c5909j = (C5909j) arrayList.get(i12);
        C5909j c5909j2 = (C5909j) arrayList4.get(i13 - 1);
        if (i17 == c5909j.mo13546c()) {
            int iIntValue = ((Number) arrayList5.get(i12)).intValue();
            int i19 = i12 + 1;
            C5909j c5909j3 = (C5909j) arrayList4.get(i19);
            i14 = i19;
            i15 = iIntValue;
            c5909j = c5909j3;
        } else {
            i14 = i12;
            i15 = -1;
        }
        if (c5909j.mo13549f(i17) == c5909j2.mo13549f(i17)) {
            int iMin = Math.min(c5909j.mo13546c(), c5909j2.mo13546c());
            int i21 = 0;
            for (int i22 = i17; i22 < iMin && c5909j.mo13549f(i22) == c5909j2.mo13549f(i22); i22++) {
                i21++;
            }
            long j13 = 4;
            long j14 = (c5906g.f26512b / j13) + j11 + ((long) 2) + ((long) i21) + 1;
            c5906g.m13533h0(-i21);
            c5906g.m13533h0(i15);
            int i23 = i17 + i21;
            while (i17 < i23) {
                c5906g.m13533h0(c5909j.mo13549f(i17) & ScoverState.TYPE_NFC_SMART_COVER);
                i17++;
            }
            if (i14 + 1 == i13) {
                if (i23 != ((C5909j) arrayList4.get(i14)).mo13546c()) {
                    throw new IllegalStateException("Check failed.");
                }
                c5906g.m13533h0(((Number) arrayList5.get(i14)).intValue());
                return;
            } else {
                C5906g c5906g2 = new C5906g();
                c5906g.m13533h0(((int) ((c5906g2.f26512b / j13) + j14)) * (-1));
                m13493c(j14, c5906g2, i23, arrayList4, i14, i13, arrayList5);
                c5906g.m13520X(c5906g2);
                return;
            }
        }
        int i24 = 1;
        for (int i25 = i14 + 1; i25 < i13; i25++) {
            if (((C5909j) arrayList4.get(i25 - 1)).mo13549f(i17) != ((C5909j) arrayList4.get(i25)).mo13549f(i17)) {
                i24++;
            }
        }
        long j15 = 4;
        long j16 = (c5906g.f26512b / j15) + j11 + ((long) 2) + ((long) (i24 * 2));
        c5906g.m13533h0(i24);
        c5906g.m13533h0(i15);
        for (int i26 = i14; i26 < i13; i26++) {
            int iMo13549f = ((C5909j) arrayList4.get(i26)).mo13549f(i17);
            if (i26 == i14 || iMo13549f != ((C5909j) arrayList4.get(i26 - 1)).mo13549f(i17)) {
                c5906g.m13533h0(iMo13549f & ScoverState.TYPE_NFC_SMART_COVER);
            }
        }
        C5906g c5906g3 = new C5906g();
        int i27 = i14;
        while (i27 < i13) {
            byte bMo13549f = ((C5909j) arrayList4.get(i27)).mo13549f(i17);
            int i28 = i27 + 1;
            int i29 = i28;
            while (true) {
                if (i29 >= i13) {
                    i29 = i13;
                    break;
                } else if (bMo13549f != ((C5909j) arrayList4.get(i29)).mo13549f(i17)) {
                    break;
                } else {
                    i29++;
                }
            }
            if (i28 == i29 && i17 + 1 == ((C5909j) arrayList4.get(i27)).mo13546c()) {
                c5906g.m13533h0(((Number) arrayList5.get(i27)).intValue());
                arrayList3 = arrayList5;
                j12 = j16;
                i16 = i29;
            } else {
                c5906g.m13533h0(((int) ((c5906g3.f26512b / j15) + j16)) * (-1));
                arrayList3 = arrayList5;
                j12 = j16;
                i16 = i29;
                m13493c(j12, c5906g3, i17 + 1, arrayList, i27, i16, arrayList3);
                arrayList4 = arrayList;
            }
            j16 = j12;
            i27 = i16;
            arrayList5 = arrayList3;
        }
        c5906g.m13520X(c5906g3);
    }

    /* JADX INFO: renamed from: d */
    public static final void m13494d(long j11, long j12, long j13) {
        if ((j12 | j13) < 0 || j12 > j11 || j11 - j12 < j13) {
            StringBuilder sbM169u = AbstractC0073a.m169u(j11, "size=", " offset=");
            sbM169u.append(j12);
            sbM169u.append(" byteCount=");
            sbM169u.append(j13);
            throw new ArrayIndexOutOfBoundsException(sbM169u.toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m13495e(AssertionError assertionError) {
        Logger logger = AbstractC5914o.f26528a;
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? AbstractC12165o.m21672s(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static C5915p m13496f(C5909j... c5909jArr) {
        if (c5909jArr.length == 0) {
            return new C5915p(new C5909j[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(new C7327j(c5909jArr, false));
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList2.add(-1);
        }
        int length = c5909jArr.length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            arrayList2.set(AbstractC7333p.m15772b(arrayList, c5909jArr[i12]), Integer.valueOf(i13));
            i12++;
            i13++;
        }
        if (((C5909j) arrayList.get(0)).mo13546c() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i14 = 0;
        while (i14 < arrayList.size()) {
            C5909j prefix = (C5909j) arrayList.get(i14);
            int i15 = i14 + 1;
            int i16 = i15;
            while (i16 < arrayList.size()) {
                C5909j c5909j = (C5909j) arrayList.get(i16);
                c5909j.getClass();
                AbstractC6405j.m14278f(prefix, "prefix");
                if (!c5909j.mo13550h(prefix, prefix.mo13546c())) {
                    break;
                }
                if (c5909j.mo13546c() == prefix.mo13546c()) {
                    throw new IllegalArgumentException(("duplicate option: " + c5909j).toString());
                }
                if (((Number) arrayList2.get(i16)).intValue() > ((Number) arrayList2.get(i14)).intValue()) {
                    arrayList.remove(i16);
                    arrayList2.remove(i16);
                } else {
                    i16++;
                }
            }
            i14 = i15;
        }
        C5906g c5906g = new C5906g();
        m13493c(0L, c5906g, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i17 = (int) (c5906g.f26512b / ((long) 4));
        int[] iArr = new int[i17];
        for (int i18 = 0; i18 < i17; i18++) {
            iArr[i18] = c5906g.readInt();
        }
        Object[] objArrCopyOf = Arrays.copyOf(c5909jArr, c5909jArr.length);
        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
        return new C5915p((C5909j[]) objArrCopyOf, iArr);
    }

    /* JADX INFO: renamed from: g */
    public static final C5902c m13497g(Socket socket) throws IOException {
        Logger logger = AbstractC5914o.f26528a;
        AbstractC6405j.m14278f(socket, "<this>");
        C5923x c5923x = new C5923x(socket);
        OutputStream outputStream = socket.getOutputStream();
        AbstractC6405j.m14277e(outputStream, "getOutputStream(...)");
        return new C5902c(c5923x, new C5902c(outputStream, c5923x));
    }

    /* JADX INFO: renamed from: h */
    public static final C5903d m13498h(InputStream inputStream) {
        Logger logger = AbstractC5914o.f26528a;
        AbstractC6405j.m14278f(inputStream, "<this>");
        return new C5903d(inputStream, new C5900a0());
    }

    /* JADX INFO: renamed from: i */
    public static final C5903d m13499i(Socket socket) throws IOException {
        Logger logger = AbstractC5914o.f26528a;
        AbstractC6405j.m14278f(socket, "<this>");
        C5923x c5923x = new C5923x(socket);
        InputStream inputStream = socket.getInputStream();
        AbstractC6405j.m14277e(inputStream, "getInputStream(...)");
        return new C5903d(c5923x, new C5903d(inputStream, c5923x));
    }

    /* JADX INFO: renamed from: j */
    public static final String m13500j(int i11) {
        if (i11 == 0) {
            return "0";
        }
        char[] cArr = AbstractC6247b.f27689a;
        int i12 = 0;
        char[] cArr2 = {cArr[(i11 >> 28) & 15], cArr[(i11 >> 24) & 15], cArr[(i11 >> 20) & 15], cArr[(i11 >> 16) & 15], cArr[(i11 >> 12) & 15], cArr[(i11 >> 8) & 15], cArr[(i11 >> 4) & 15], cArr[i11 & 15]};
        while (i12 < 8 && cArr2[i12] == '0') {
            i12++;
        }
        AbstractC11287rf.m20550a(i12, 8, 8);
        return new String(cArr2, i12, 8 - i12);
    }
}
