package p578y9;

import android.widget.TextView;
import java.lang.reflect.Method;
import p545x9.AbstractC11804m6;

/* JADX INFO: renamed from: y9.wc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12703wc {
    /* JADX INFO: renamed from: a */
    public static void m22211a(TextView textView, boolean z9) {
        Method methodM21105d = AbstractC11804m6.m21105d(TextView.class, "hidden_semSetButtonShapeEnabled", Boolean.TYPE);
        if (methodM21105d != null) {
            AbstractC11804m6.m21109h(textView, methodM21105d, Boolean.valueOf(z9));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m22212b(TextView textView, boolean z9, int i11) {
        Method methodM21105d = AbstractC11804m6.m21105d(TextView.class, "hidden_semSetButtonShapeEnabled", Boolean.TYPE, Integer.TYPE);
        if (methodM21105d != null) {
            AbstractC11804m6.m21109h(textView, methodM21105d, Boolean.valueOf(z9), Integer.valueOf(i11));
        }
    }
}
