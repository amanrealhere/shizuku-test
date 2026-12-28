package p545x9;

import com.samsung.android.lib.episode.EternalContract;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import p442s7.C9418e;

/* JADX INFO: renamed from: x9.o8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11830o8 {
    /* JADX INFO: renamed from: a */
    public static String m21148a(C9418e c9418e) {
        StringBuffer stringBuffer = new StringBuffer();
        if (c9418e.f38784L) {
            DecimalFormat decimalFormat = new DecimalFormat("0000", new DecimalFormatSymbols(Locale.ENGLISH));
            stringBuffer.append(decimalFormat.format(c9418e.f38787a));
            if (c9418e.f38788b == 0) {
                return stringBuffer.toString();
            }
            decimalFormat.applyPattern("'-'00");
            stringBuffer.append(decimalFormat.format(c9418e.f38788b));
            int i11 = c9418e.f38789c;
            if (i11 == 0) {
                return stringBuffer.toString();
            }
            stringBuffer.append(decimalFormat.format(i11));
            if (c9418e.f38785M) {
                stringBuffer.append('T');
                decimalFormat.applyPattern("00");
                stringBuffer.append(decimalFormat.format(c9418e.f38790d));
                stringBuffer.append(':');
                stringBuffer.append(decimalFormat.format(c9418e.f38791e));
                int i12 = c9418e.f38792f;
                if (i12 != 0 || c9418e.f38783H != 0) {
                    double d11 = ((double) c9418e.f38783H) / 1.0E9d;
                    decimalFormat.applyPattern(":00.#########");
                    stringBuffer.append(decimalFormat.format(d11 + ((double) i12)));
                }
                if (c9418e.f38786Q) {
                    int offset = c9418e.f38793s.getOffset(c9418e.m18540a().getTimeInMillis());
                    if (offset == 0) {
                        stringBuffer.append('Z');
                    } else {
                        int i13 = offset / 3600000;
                        int iAbs = Math.abs((offset % 3600000) / EternalContract.ONEUI_6_0_0);
                        decimalFormat.applyPattern("+00;-00");
                        stringBuffer.append(decimalFormat.format(i13));
                        decimalFormat.applyPattern(":00");
                        stringBuffer.append(decimalFormat.format(iAbs));
                    }
                }
            }
        }
        return stringBuffer.toString();
    }
}
