package p081d2;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: d2.z1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3820z1 {
    /* JADX INFO: renamed from: a */
    default long mo3079a() {
        float f11 = 48;
        return (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & SeslTokenColorPrimitives.basic_token_gray_white);
    }

    /* JADX INFO: renamed from: b */
    default float mo11168b() {
        return Float.MAX_VALUE;
    }

    /* JADX INFO: renamed from: c */
    float mo3080c();
}
