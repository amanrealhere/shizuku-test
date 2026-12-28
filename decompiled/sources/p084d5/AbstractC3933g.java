package p084d5;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Pattern;
import p004a3.AbstractC0073a;
import p578y9.AbstractC12508lf;

/* JADX INFO: renamed from: d5.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3933g {

    /* JADX INFO: renamed from: a */
    public static final int f20530a;

    /* JADX INFO: renamed from: b */
    public static final String f20531b;

    /* JADX INFO: renamed from: c */
    public static HashMap f20532c;

    /* JADX INFO: renamed from: d */
    public static final String[] f20533d;

    /* JADX INFO: renamed from: e */
    public static final String[] f20534e;

    static {
        int i11 = Build.VERSION.SDK_INT;
        f20530a = i11;
        String str = Build.DEVICE;
        String str2 = Build.MANUFACTURER;
        f20531b = str + ArcCommonLog.TAG_COMMA + Build.MODEL + ArcCommonLog.TAG_COMMA + str2 + ArcCommonLog.TAG_COMMA + i11;
        Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        Pattern.compile("%([A-Fa-f0-9]{2})");
        Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f20533d = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f20534e = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
    }

    /* JADX INFO: renamed from: a */
    public static void m11366a(int i11) {
        Integer.toString(i11, 36);
    }

    /* JADX INFO: renamed from: b */
    public static long m11367b(long j11) {
        return (j11 == -9223372036854775807L || j11 == Long.MIN_VALUE) ? j11 : j11 * 1000;
    }

    /* JADX INFO: renamed from: c */
    public static String m11368c(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strM22025b = AbstractC12508lf.m22025b(str);
        int i11 = 0;
        String str2 = strM22025b.split("-", 2)[0];
        if (f20532c == null) {
            String[] iSOLanguages = Locale.getISOLanguages();
            int length = iSOLanguages.length;
            String[] strArr = f20533d;
            HashMap map = new HashMap(length + strArr.length);
            for (String str3 : iSOLanguages) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        map.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            for (int i12 = 0; i12 < strArr.length; i12 += 2) {
                map.put(strArr[i12], strArr[i12 + 1]);
            }
            f20532c = map;
        }
        String str4 = (String) f20532c.get(str2);
        if (str4 != null) {
            StringBuilder sbM170v = AbstractC0073a.m170v(str4);
            sbM170v.append(strM22025b.substring(str2.length()));
            strM22025b = sbM170v.toString();
            str2 = str4;
        }
        if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
            return strM22025b;
        }
        while (true) {
            String[] strArr2 = f20534e;
            if (i11 >= strArr2.length) {
                return strM22025b;
            }
            if (strM22025b.startsWith(strArr2[i11])) {
                return strArr2[i11 + 1] + strM22025b.substring(strArr2[i11].length());
            }
            i11 += 2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m11369d(Handler handler, Runnable runnable) {
        if (handler.getLooper().getThread().isAlive()) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }
}
