package org.bouncycastle.jcajce.provider.asymmetric.util;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;

/* JADX INFO: loaded from: classes2.dex */
public class PrimeCertaintyCalculator {
    /* JADX INFO: renamed from: a */
    public static int m16761a(int i11) {
        if (i11 <= 1024) {
            return 80;
        }
        return (((i11 - 1) / SpenSettingSelectionInfo.FIND_TYPE_FORMULA) * 16) + 96;
    }
}
