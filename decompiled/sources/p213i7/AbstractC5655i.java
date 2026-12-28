package p213i7;

import android.app.Application;
import android.content.Context;
import androidx.work.Configuration;
import kotlin.jvm.internal.AbstractC6405j;
import p606z6.C13066y;

/* JADX INFO: renamed from: i7.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5655i {
    static {
        AbstractC6405j.m14277e(C13066y.m22548g("ProcessUtils"), "tagWithPrefix(...)");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m13184a(Context context, Configuration configuration) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(configuration, "configuration");
        String processName = Application.getProcessName();
        AbstractC6405j.m14277e(processName, "getProcessName(...)");
        String str = configuration.f3432l;
        return (str == null || str.length() == 0) ? processName.equals(context.getApplicationInfo().processName) : processName.equals(str);
    }
}
