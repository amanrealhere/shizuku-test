package p244jq;

import android.content.SharedPreferences;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.captureplugin.CapturePluginUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.HashMap;
import java.util.Set;
import java.util.function.BiConsumer;
import kotlin.jvm.internal.AbstractC6405j;
import mn.C7288c;

/* JADX INFO: renamed from: jq.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6183c implements BiConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27517a;

    public /* synthetic */ C6183c(int i11) {
        this.f27517a = i11;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f27517a) {
            case 0:
                HashMap obj3 = (HashMap) obj;
                HashMap other = (HashMap) obj2;
                AbstractC6405j.m14278f(obj3, "obj");
                AbstractC6405j.m14278f(other, "other");
                obj3.putAll(other);
                break;
            case 1:
                Throwable th2 = (Throwable) obj2;
                Uri uri = CapturePluginUtils.f12888a;
                if (th2 != null) {
                    Log.m6502b("CapturePluginUtils", "Error during get value from plugin " + th2);
                }
                break;
            case 2:
                C7288c c7288c = (C7288c) obj;
                ((SharedPreferences) c7288c.f30825c.f4851b).edit().putBoolean(c7288c.f30823a, ((Boolean) obj2).booleanValue()).apply();
                break;
            case 3:
                C7288c c7288c2 = (C7288c) obj;
                ((SharedPreferences) c7288c2.f30825c.f4851b).edit().putFloat(c7288c2.f30823a, ((Float) obj2).floatValue()).apply();
                break;
            case 4:
                C7288c c7288c3 = (C7288c) obj;
                ((SharedPreferences) c7288c3.f30825c.f4851b).edit().putInt(c7288c3.f30823a, ((Integer) obj2).intValue()).apply();
                break;
            case 5:
                C7288c c7288c4 = (C7288c) obj;
                ((SharedPreferences) c7288c4.f30825c.f4851b).edit().putLong(c7288c4.f30823a, ((Long) obj2).longValue()).apply();
                break;
            case 6:
                C7288c c7288c5 = (C7288c) obj;
                ((SharedPreferences) c7288c5.f30825c.f4851b).edit().putString(c7288c5.f30823a, (String) obj2).apply();
                break;
            default:
                C7288c c7288c6 = (C7288c) obj;
                ((SharedPreferences) c7288c6.f30825c.f4851b).edit().putStringSet(c7288c6.f30823a, (Set) obj2).apply();
                break;
        }
    }
}
