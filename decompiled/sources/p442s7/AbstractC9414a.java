package p442s7;

import com.samsung.android.sdk.cover.ScoverState;

/* JADX INFO: renamed from: s7.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9414a {

    /* JADX INFO: renamed from: a */
    public static final byte[] f38776a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: b */
    public static final byte[] f38777b = new byte[ScoverState.TYPE_NFC_SMART_COVER];

    static {
        int i11 = 0;
        for (int i12 = 0; i12 < 255; i12++) {
            f38777b[i12] = -1;
        }
        while (true) {
            byte[] bArr = f38776a;
            if (i11 >= bArr.length) {
                byte[] bArr2 = f38777b;
                bArr2[9] = -2;
                bArr2[10] = -2;
                bArr2[13] = -2;
                bArr2[32] = -2;
                bArr2[61] = -3;
                return;
            }
            f38777b[bArr[i11]] = (byte) i11;
            i11++;
        }
    }
}
