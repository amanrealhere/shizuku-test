package p522w9;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: w9.gg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11080gg {
    /* JADX INFO: renamed from: a */
    public static String m20394a(int i11, int i12, int i13) {
        StringBuffer stringBuffer = new StringBuffer(80);
        int i14 = (~i12) & i11;
        int i15 = i11 & i12;
        if ((i15 & 1) != 0) {
            stringBuffer.append("|public");
        }
        if ((i15 & 2) != 0) {
            stringBuffer.append("|private");
        }
        if ((i15 & 4) != 0) {
            stringBuffer.append("|protected");
        }
        if ((i15 & 8) != 0) {
            stringBuffer.append("|static");
        }
        if ((i15 & 16) != 0) {
            stringBuffer.append("|final");
        }
        if ((i15 & 32) != 0) {
            if (i13 == 1) {
                stringBuffer.append("|super");
            } else {
                stringBuffer.append("|synchronized");
            }
        }
        if ((i15 & 64) != 0) {
            if (i13 == 3) {
                stringBuffer.append("|bridge");
            } else {
                stringBuffer.append("|volatile");
            }
        }
        if ((i15 & 128) != 0) {
            if (i13 == 3) {
                stringBuffer.append("|varargs");
            } else {
                stringBuffer.append("|transient");
            }
        }
        if ((i15 & 256) != 0) {
            stringBuffer.append("|native");
        }
        if ((i15 & 512) != 0) {
            stringBuffer.append("|interface");
        }
        if ((i15 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            stringBuffer.append("|abstract");
        }
        if ((i15 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
            stringBuffer.append("|strictfp");
        }
        if ((i15 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
            stringBuffer.append("|synthetic");
        }
        if ((i15 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
            stringBuffer.append("|annotation");
        }
        if ((i15 & 16384) != 0) {
            stringBuffer.append("|enum");
        }
        if ((65536 & i15) != 0) {
            stringBuffer.append("|constructor");
        }
        if ((i15 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0) {
            stringBuffer.append("|declared_synchronized");
        }
        if (i14 != 0 || stringBuffer.length() == 0) {
            stringBuffer.append('|');
            stringBuffer.append(AbstractC11828o6.m21129b(i14));
        }
        return stringBuffer.substring(1);
    }
}
