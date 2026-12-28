package p556xn;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.pm.SemUserInfo;
import android.os.Build;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import bd.C1106b;
import com.samsung.android.lib.episode.EternalContract;
import mn.AbstractC7286a;
import p324nn.AbstractC7563a;
import p324nn.C7568f;
import p348on.C7886d;
import vn.C10764b;

/* JADX INFO: renamed from: xn.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12035a {

    /* JADX INFO: renamed from: a */
    public static final C1106b f45835a = new C1106b("DeviceUtil");

    /* JADX INFO: renamed from: b */
    public static final String f45836b = "";

    /* JADX INFO: renamed from: c */
    public static final String[] f45837c = {"ro.csc.sales_code", "persist.omc.sales_code", "ril.sales_code", "persist.audio.sales_code"};

    /* JADX INFO: renamed from: d */
    public static final C10764b f45838d = new C10764b(6);

    /* JADX INFO: renamed from: a */
    public static String m21465a() {
        C7568f c7568f;
        String strM21472h;
        try {
            String[] strArr = f45837c;
            int length = strArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    strM21472h = "";
                    break;
                }
                strM21472h = m21472h(strArr[i11], "");
                if (!AbstractC12036b.m21477d(strM21472h)) {
                    break;
                }
                i11++;
            }
            c7568f = new C7568f(strM21472h);
        } catch (Throwable th2) {
            th2.printStackTrace();
            c7568f = new C7568f("", AbstractC7563a.m16099a(th2));
        }
        return (String) c7568f.f31666d;
    }

    /* JADX INFO: renamed from: b */
    public static String m21466b(Context context) {
        C7568f c7568f;
        String str;
        C7568f c7568f2;
        C7568f c7568f3;
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            try {
                c7568f = new C7568f(BluetoothAdapter.getDefaultAdapter().getName());
            } catch (Throwable th2) {
                c7568f = new C7568f("", AbstractC7563a.m16099a(th2));
            }
            str = (String) c7568f.f31666d;
        } else {
            try {
                c7568f2 = new C7568f(Settings.System.getString(context.getContentResolver(), "device_name"));
            } catch (Throwable th3) {
                c7568f2 = new C7568f("", AbstractC7563a.m16099a(th3));
            }
            String str2 = (String) c7568f2.f31666d;
            if (AbstractC12036b.m21477d(str2)) {
                try {
                    c7568f3 = new C7568f(Settings.Global.getString(context.getContentResolver(), "device_name"));
                } catch (Throwable th4) {
                    c7568f3 = new C7568f("", AbstractC7563a.m16099a(th4));
                }
                str = (String) c7568f3.f31666d;
            } else {
                str = str2;
            }
        }
        return TextUtils.isEmpty(str) ? Build.MODEL : str;
    }

    /* JADX INFO: renamed from: c */
    public static String m21467c(Context context) throws C7886d {
        if (AbstractC12036b.m21477d(f45836b)) {
            throw new C7886d(70000000, "Runtime policy error. DeviceIdSupplier is null.");
        }
        return f45836b;
    }

    /* JADX INFO: renamed from: d */
    public static String m21468d(String str) {
        return (str == null || str.isEmpty() || str.length() < 3) ? "" : str.substring(0, 3);
    }

    /* JADX INFO: renamed from: e */
    public static String m21469e(String str) {
        return (str == null || str.isEmpty() || str.length() < 3) ? "" : str.substring(3);
    }

    /* JADX INFO: renamed from: f */
    public static String m21470f(Context context) {
        C7568f c7568f;
        f45835a.m2770e("getSimMcc");
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
            c7568f = new C7568f(telephonyManager == null ? "" : m21468d(telephonyManager.getSimOperator()));
        } catch (Throwable th2) {
            th2.printStackTrace();
            c7568f = new C7568f("", AbstractC7563a.m16099a(th2));
        }
        return (String) c7568f.f31666d;
    }

    /* JADX INFO: renamed from: g */
    public static String m21471g(Context context) {
        C7568f c7568f;
        String strM21469e;
        C1106b c1106b = f45835a;
        c1106b.m2770e("getSimMnc");
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
            if (telephonyManager == null) {
                Log.e(c1106b.f4934b, " : getSimMnc() : The telephonyManager is null.");
                strM21469e = "";
            } else {
                strM21469e = m21469e(telephonyManager.getSimOperator());
            }
            c7568f = new C7568f(strM21469e);
        } catch (Throwable th2) {
            th2.printStackTrace();
            c7568f = new C7568f("", AbstractC7563a.m16099a(th2));
        }
        return (String) c7568f.f31666d;
    }

    /* JADX INFO: renamed from: h */
    public static String m21472h(String str, String str2) {
        C7568f c7568f;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            c7568f = new C7568f((String) cls.getMethod("get", String.class).invoke(cls, str));
        } catch (Throwable th2) {
            th2.printStackTrace();
            c7568f = new C7568f(str2, AbstractC7563a.m16099a(th2));
        }
        return (String) c7568f.f31666d;
    }

    /* JADX INFO: renamed from: i */
    public static int m21473i() {
        return ((Integer) SemUserInfo.class.getDeclaredMethod("getFlags", null).invoke(((UserManager) AbstractC7286a.m15613a().getSystemService(UserManager.class)).semGetSemUserInfo(UserHandle.getUserHandleForUid(Process.myUid()).semGetIdentifier()), null)).intValue();
    }
}
