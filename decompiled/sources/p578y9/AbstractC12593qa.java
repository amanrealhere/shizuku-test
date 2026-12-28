package p578y9;

import android.graphics.Bitmap;
import com.samsung.android.sdk.cover.ScoverState;
import id.C5673a;
import java.nio.ByteBuffer;
import p172g9.AbstractC5116s;
import p474u9.AbstractC10177l0;
import p477ud.C10373a;

/* JADX INFO: renamed from: y9.qa */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12593qa {
    /* JADX INFO: renamed from: a */
    public static ByteBuffer m22122a(C10373a c10373a) throws C5673a {
        int i11 = c10373a.f41547d;
        if (i11 != -1) {
            if (i11 == 17) {
                AbstractC5116s.m12595e(null);
                throw null;
            }
            if (i11 == 35) {
                AbstractC5116s.m12595e(null);
                throw null;
            }
            if (i11 != 842094169) {
                throw new C5673a("Unsupported image format", 13);
            }
            AbstractC5116s.m12595e(null);
            throw null;
        }
        Bitmap bitmapCopy = c10373a.f41544a;
        AbstractC5116s.m12595e(bitmapCopy);
        if (bitmapCopy.getConfig() == Bitmap.Config.HARDWARE) {
            bitmapCopy = bitmapCopy.copy(Bitmap.Config.ARGB_8888, bitmapCopy.isMutable());
        }
        Bitmap bitmap = bitmapCopy;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i12 = width * height;
        int[] iArr = new int[i12];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int iCeil = (int) Math.ceil(((double) height) / 2.0d);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(((iCeil + iCeil) * ((int) Math.ceil(((double) width) / 2.0d))) + i12);
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < height; i15++) {
            int i16 = 0;
            while (i16 < width) {
                int i17 = iArr[i14];
                int i18 = i17 >> 16;
                int i19 = i17 >> 8;
                int i21 = i17 & ScoverState.TYPE_NFC_SMART_COVER;
                int i22 = i13 + 1;
                int i23 = i18 & ScoverState.TYPE_NFC_SMART_COVER;
                int i24 = i19 & ScoverState.TYPE_NFC_SMART_COVER;
                byteBufferAllocateDirect.put(i13, (byte) Math.min(ScoverState.TYPE_NFC_SMART_COVER, (AbstractC10177l0.m19434B(i21, 25, (i24 * 129) + (i23 * 66), 128) >> 8) + 16));
                if (i15 % 2 == 0 && i14 % 2 == 0) {
                    int i25 = i23 * 112;
                    int i26 = (((i25 - (i24 * 94)) - (i21 * 18)) + 128) >> 8;
                    int i27 = (((((i23 * (-38)) - (i24 * 74)) + (i21 * 112)) + 128) >> 8) + 128;
                    int i28 = i12 + 1;
                    byteBufferAllocateDirect.put(i12, (byte) Math.min(ScoverState.TYPE_NFC_SMART_COVER, i26 + 128));
                    i12 += 2;
                    byteBufferAllocateDirect.put(i28, (byte) Math.min(ScoverState.TYPE_NFC_SMART_COVER, i27));
                }
                i14++;
                i16++;
                i13 = i22;
            }
        }
        return byteBufferAllocateDirect;
    }
}
