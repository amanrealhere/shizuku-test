package p522w9;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;

/* JADX INFO: renamed from: w9.k1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11140k1 {
    /* JADX INFO: renamed from: a */
    public static float m20436a(float f11) {
        return f11 <= 0.04045f ? f11 / 12.92f : (float) Math.pow((f11 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* JADX INFO: renamed from: b */
    public static float m20437b(float f11) {
        return f11 <= 0.0031308f ? f11 * 12.92f : (float) ((Math.pow(f11, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    /* JADX INFO: renamed from: c */
    public static int m20438c(float f11, int i11, int i12) {
        if (i11 == i12 || f11 <= 0.0f) {
            return i11;
        }
        if (f11 >= 1.0f) {
            return i12;
        }
        float f12 = ((i11 >> 24) & ScoverState.TYPE_NFC_SMART_COVER) / 255.0f;
        float f13 = ((i11 >> 16) & ScoverState.TYPE_NFC_SMART_COVER) / 255.0f;
        float f14 = ((i11 >> 8) & ScoverState.TYPE_NFC_SMART_COVER) / 255.0f;
        float f15 = (i11 & ScoverState.TYPE_NFC_SMART_COVER) / 255.0f;
        float f16 = ((i12 >> 24) & ScoverState.TYPE_NFC_SMART_COVER) / 255.0f;
        float f17 = ((i12 >> 16) & ScoverState.TYPE_NFC_SMART_COVER) / 255.0f;
        float f18 = ((i12 >> 8) & ScoverState.TYPE_NFC_SMART_COVER) / 255.0f;
        float f19 = (i12 & ScoverState.TYPE_NFC_SMART_COVER) / 255.0f;
        float fM20436a = m20436a(f13);
        float fM20436a2 = m20436a(f14);
        float fM20436a3 = m20436a(f15);
        float fM20436a4 = m20436a(f17);
        float fM20436a5 = m20436a(f18);
        float fM20436a6 = m20436a(f19);
        float fM8484a = AbstractC2834b.m8484a(f16, f12, f11, f12);
        float fM8484a2 = AbstractC2834b.m8484a(fM20436a4, fM20436a, f11, fM20436a);
        float fM8484a3 = AbstractC2834b.m8484a(fM20436a5, fM20436a2, f11, fM20436a2);
        float fM8484a4 = AbstractC2834b.m8484a(fM20436a6, fM20436a3, f11, fM20436a3);
        float fM20437b = m20437b(fM8484a2) * 255.0f;
        float fM20437b2 = m20437b(fM8484a3) * 255.0f;
        return Math.round(m20437b(fM8484a4) * 255.0f) | (Math.round(fM20437b) << 16) | (Math.round(fM8484a * 255.0f) << 24) | (Math.round(fM20437b2) << 8);
    }
}
