package p185h5;

import android.graphics.Color;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;
import p004a3.C0079g;
import p301m3.AbstractC7140c;

/* JADX INFO: renamed from: h5.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5318b {

    /* JADX INFO: renamed from: f */
    public static final C0079g f24673f = new C0079g(10);

    /* JADX INFO: renamed from: a */
    public final int[] f24674a;

    /* JADX INFO: renamed from: b */
    public final int[] f24675b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f24676c;

    /* JADX INFO: renamed from: d */
    public final C5319c[] f24677d;

    /* JADX INFO: renamed from: e */
    public final float[] f24678e = new float[3];

    public C5318b(int[] iArr, C5319c[] c5319cArr) {
        C5317a c5317a;
        this.f24677d = c5319cArr;
        int[] iArr2 = new int[SpenSettingSelectionInfo.FIND_TYPE_VIDEO];
        this.f24675b = iArr2;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            int i12 = iArr[i11];
            int iM12791b = m12791b(Color.blue(i12), 8, 5) | (m12791b(Color.red(i12), 8, 5) << 10) | (m12791b(Color.green(i12), 8, 5) << 5);
            iArr[i11] = iM12791b;
            iArr2[iM12791b] = iArr2[iM12791b] + 1;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < 32768; i14++) {
            if (iArr2[i14] > 0) {
                int iRgb = Color.rgb(m12791b((i14 >> 10) & 31, 5, 8), m12791b((i14 >> 5) & 31, 5, 8), m12791b(i14 & 31, 5, 8));
                float[] fArr = this.f24678e;
                ThreadLocal threadLocal = AbstractC7140c.f30398a;
                AbstractC7140c.m15467a(Color.red(iRgb), Color.green(iRgb), Color.blue(iRgb), fArr);
                if (m12792c(fArr)) {
                    iArr2[i14] = 0;
                }
            }
            if (iArr2[i14] > 0) {
                i13++;
            }
        }
        int[] iArr3 = new int[i13];
        this.f24674a = iArr3;
        int i15 = 0;
        for (int i16 = 0; i16 < 32768; i16++) {
            if (iArr2[i16] > 0) {
                iArr3[i15] = i16;
                i15++;
            }
        }
        if (i13 <= 3) {
            this.f24676c = new ArrayList();
            for (int i17 = 0; i17 < i13; i17++) {
                int i18 = iArr3[i17];
                this.f24676c.add(new C5320d(Color.rgb(m12791b((i18 >> 10) & 31, 5, 8), m12791b((i18 >> 5) & 31, 5, 8), m12791b(i18 & 31, 5, 8)), iArr2[i18]));
            }
            return;
        }
        PriorityQueue<C5317a> priorityQueue = new PriorityQueue(3, f24673f);
        priorityQueue.offer(new C5317a(this, 0, this.f24674a.length - 1));
        while (priorityQueue.size() < 3 && (c5317a = (C5317a) priorityQueue.poll()) != null) {
            int i19 = c5317a.f24664b;
            int iMin = c5317a.f24663a;
            if ((i19 + 1) - iMin <= 1) {
                break;
            }
            C5318b c5318b = c5317a.f24672j;
            if ((i19 + 1) - iMin <= 1) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int i21 = c5317a.f24667e - c5317a.f24666d;
            int i22 = c5317a.f24669g - c5317a.f24668f;
            int i23 = c5317a.f24671i - c5317a.f24670h;
            int i24 = (i21 < i22 || i21 < i23) ? (i22 < i21 || i22 < i23) ? -1 : -2 : -3;
            int[] iArr4 = c5318b.f24674a;
            int[] iArr5 = c5318b.f24675b;
            m12790a(i24, iMin, i19, iArr4);
            Arrays.sort(iArr4, iMin, c5317a.f24664b + 1);
            m12790a(i24, iMin, c5317a.f24664b, iArr4);
            int i25 = c5317a.f24665c / 2;
            int i26 = 0;
            int i27 = iMin;
            while (true) {
                int i28 = c5317a.f24664b;
                if (i27 > i28) {
                    break;
                }
                i26 += iArr5[iArr4[i27]];
                if (i26 >= i25) {
                    iMin = Math.min(i28 - 1, i27);
                    break;
                }
                i27++;
            }
            C5317a c5317a2 = new C5317a(c5318b, iMin + 1, c5317a.f24664b);
            c5317a.f24664b = iMin;
            c5317a.m12788a();
            priorityQueue.offer(c5317a2);
            priorityQueue.offer(c5317a);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        for (C5317a c5317a3 : priorityQueue) {
            C5318b c5318b2 = c5317a3.f24672j;
            int[] iArr6 = c5318b2.f24674a;
            int[] iArr7 = c5318b2.f24675b;
            int i29 = 0;
            int i31 = 0;
            int i32 = 0;
            int i33 = 0;
            for (int i34 = c5317a3.f24663a; i34 <= c5317a3.f24664b; i34++) {
                int i35 = iArr6[i34];
                int i36 = iArr7[i35];
                i31 += i36;
                i29 = (((i35 >> 10) & 31) * i36) + i29;
                i32 = (((i35 >> 5) & 31) * i36) + i32;
                i33 += i36 * (i35 & 31);
            }
            float f11 = i31;
            C5320d c5320d = new C5320d(Color.rgb(m12791b(Math.round(i29 / f11), 5, 8), m12791b(Math.round(i32 / f11), 5, 8), m12791b(Math.round(i33 / f11), 5, 8)), i31);
            if (!m12792c(c5320d.m12794b())) {
                arrayList.add(c5320d);
            }
        }
        this.f24676c = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static void m12790a(int i11, int i12, int i13, int[] iArr) {
        if (i11 == -2) {
            while (i12 <= i13) {
                int i14 = iArr[i12];
                iArr[i12] = (i14 & 31) | (((i14 >> 5) & 31) << 10) | (((i14 >> 10) & 31) << 5);
                i12++;
            }
            return;
        }
        if (i11 != -1) {
            return;
        }
        while (i12 <= i13) {
            int i15 = iArr[i12];
            iArr[i12] = ((i15 >> 10) & 31) | ((i15 & 31) << 10) | (((i15 >> 5) & 31) << 5);
            i12++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m12791b(int i11, int i12, int i13) {
        return (i13 > i12 ? i11 << (i13 - i12) : i11 >> (i12 - i13)) & ((1 << i13) - 1);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12792c(float[] fArr) {
        C5319c[] c5319cArr = this.f24677d;
        if (c5319cArr != null && c5319cArr.length > 0) {
            for (C5319c c5319c : c5319cArr) {
                c5319c.getClass();
                float f11 = fArr[2];
                if (f11 < 0.95f && f11 > 0.05f) {
                    float f12 = fArr[0];
                    if (f12 < 10.0f || f12 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
