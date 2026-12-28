package p556xn;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import p324nn.AbstractC7563a;
import p324nn.C7568f;

/* JADX INFO: renamed from: xn.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12036b {

    /* JADX INFO: renamed from: a */
    public static final char[] f45839a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a */
    public static String m21474a(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i11 = 0;
        for (byte b9 : bArr) {
            int i12 = i11 + 1;
            char[] cArr2 = f45839a;
            cArr[i11] = cArr2[(b9 & 240) >>> 4];
            i11 += 2;
            cArr[i12] = cArr2[b9 & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21475b(CharSequence charSequence, String str) {
        int length;
        if (charSequence == str) {
            return true;
        }
        if (charSequence != null && str != null && (length = charSequence.length()) == str.length()) {
            if (charSequence instanceof String) {
                return charSequence.equals(str);
            }
            for (int i11 = 0; i11 < length; i11++) {
                if (charSequence.charAt(i11) == str.charAt(i11)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m21476c(Context context, int i11) {
        C7568f c7568f;
        Boolean bool = Boolean.FALSE;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            c7568f = new C7568f(networkCapabilities != null ? Boolean.valueOf(networkCapabilities.hasTransport(i11)) : bool);
        } catch (Throwable th2) {
            th2.printStackTrace();
            c7568f = new C7568f(bool, AbstractC7563a.m16099a(th2));
        }
        return ((Boolean) c7568f.f31666d).booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m21477d(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }
}
