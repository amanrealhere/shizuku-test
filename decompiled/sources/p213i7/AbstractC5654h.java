package p213i7;

import android.content.ComponentName;
import android.content.Context;
import com.samsung.android.app.routine.CaptureRoutineContract;
import p606z6.C13066y;

/* JADX INFO: renamed from: i7.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5654h {

    /* JADX INFO: renamed from: a */
    public static final String f25757a = C13066y.m22548g("PackageManagerHelper");

    /* JADX INFO: renamed from: a */
    public static void m13183a(Context context, Class cls, boolean z9) {
        String str = f25757a;
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, cls.getName()));
            boolean z11 = false;
            if (componentEnabledSetting != 0 && componentEnabledSetting == 1) {
                z11 = true;
            }
            if (z9 == z11) {
                C13066y.m22547e().m22549a(str, "Skipping component enablement for ".concat(cls.getName()));
                return;
            }
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z9 ? 1 : 2, 1);
            C13066y c13066yM22547e = C13066y.m22547e();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append(" ");
            sb2.append(z9 ? CaptureRoutineContract.Tool.PARAM_ENABLED : "disabled");
            c13066yM22547e.m22549a(str, sb2.toString());
        } catch (Exception e2) {
            C13066y c13066yM22547e2 = C13066y.m22547e();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(cls.getName());
            sb3.append("could not be ");
            sb3.append(z9 ? CaptureRoutineContract.Tool.PARAM_ENABLED : "disabled");
            c13066yM22547e2.m22550b(str, sb3.toString(), e2);
        }
    }
}
