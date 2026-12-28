package c50;

import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.MOCRLang;

/* JADX INFO: renamed from: c50.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1560d {

    /* JADX INFO: renamed from: a */
    public static final short[] f6370a = new short[128];

    /* JADX INFO: renamed from: b */
    public static final byte[] f6371b;

    static {
        byte[] bArr = new byte[112];
        f6371b = bArr;
        byte[] bArr2 = new byte[128];
        m3441a(bArr2, 0, 15, (byte) 1);
        m3441a(bArr2, 16, 31, (byte) 2);
        m3441a(bArr2, 32, 63, (byte) 3);
        m3441a(bArr2, 64, 65, (byte) 0);
        m3441a(bArr2, 66, 95, (byte) 4);
        m3441a(bArr2, 96, 96, (byte) 5);
        m3441a(bArr2, 97, OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, (byte) 6);
        m3441a(bArr2, 109, 109, (byte) 7);
        m3441a(bArr2, MOCRLang.TELUGU, 111, (byte) 6);
        m3441a(bArr2, 112, 112, (byte) 8);
        m3441a(bArr2, 113, 115, (byte) 9);
        m3441a(bArr2, 116, 116, (byte) 10);
        m3441a(bArr2, 117, 127, (byte) 0);
        m3441a(bArr, 0, bArr.length - 1, (byte) -2);
        m3441a(bArr, 8, 11, (byte) -1);
        m3441a(bArr, 24, 27, (byte) 0);
        m3441a(bArr, 40, 43, (byte) 16);
        m3441a(bArr, 58, 59, (byte) 0);
        m3441a(bArr, 72, 73, (byte) 0);
        m3441a(bArr, 89, 91, (byte) 16);
        m3441a(bArr, Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER, Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER, (byte) 16);
        byte[] bArr3 = {0, 0, 0, 0, 31, 15, 15, 15, 7, 7, 7};
        byte[] bArr4 = {-2, -2, -2, -2, 0, 48, 16, 64, 80, 32, 96};
        for (int i11 = 0; i11 < 128; i11++) {
            byte b9 = bArr2[i11];
            f6370a[i11] = (short) (bArr4[b9] | ((bArr3[b9] & i11) << 8));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3441a(byte[] bArr, int i11, int i12, byte b9) {
        while (i11 <= i12) {
            bArr[i11] = b9;
            i11++;
        }
    }
}
