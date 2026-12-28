package p545x9;

import android.os.Build;
import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p453t3.EnumC9711a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12691w0;

/* JADX INFO: renamed from: x9.m9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11807m9 {

    /* JADX INFO: renamed from: a */
    public static volatile long f45401a;

    /* JADX INFO: renamed from: a */
    public static final boolean m21113a(EnumC9711a category) {
        AbstractC6405j.m14278f(category, "category");
        return (f45401a & (1 << category.ordinal())) != 0;
    }

    /* JADX INFO: renamed from: b */
    public static final void m21114b(String str, EnumC9711a category, Function0 function0) {
        AbstractC6405j.m14278f(category, "category");
        if (m21113a(category)) {
            Log.d(str, "[" + category.m18994b() + "] " + ((String) function0.invoke()));
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m21115c() {
        String str = "";
        if (!AbstractC12172v.m21687h(Build.TYPE, "user", true)) {
            try {
                String strM22207a = AbstractC12691w0.m22207a("sesl.debug.log");
                if (strM22207a != null) {
                    str = strM22207a;
                }
            } catch (Exception e2) {
                Log.w("SeslDebug", "sesl.debug.logCan't check debug condition " + e2);
            }
        }
        EnumC9711a[] enumC9711aArrValues = EnumC9711a.values();
        Iterator it = AbstractC12165o.m21660O(str, new char[]{','}).iterator();
        long length = 0;
        while (it.hasNext()) {
            String lowerCase = AbstractC12165o.m21669X((String) it.next()).toString().toLowerCase(Locale.ROOT);
            AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            if (lowerCase.length() != 0) {
                if (lowerCase.equals("all")) {
                    length = (-1) >>> (64 - enumC9711aArrValues.length);
                    break;
                }
                for (EnumC9711a enumC9711a : enumC9711aArrValues) {
                    if (AbstractC6405j.m14274b(enumC9711a.m18994b(), lowerCase) || AbstractC6405j.m14274b(enumC9711a.m18993a(), lowerCase)) {
                        length |= 1 << enumC9711a.ordinal();
                    }
                }
            }
        }
        if (length == f45401a) {
            return;
        }
        f45401a = length;
        StringBuilder sbM8501r = AbstractC2834b.m8501r("sesl.debug.log=", str, " mask=0x");
        sbM8501r.append(Long.toHexString(length));
        Log.i("SeslPropLog", sbM8501r.toString());
    }
}
