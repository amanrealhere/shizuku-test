package p545x9;

import android.widget.TextView;
import kotlin.jvm.internal.AbstractC6405j;
import p362p.EnumC8074a;

/* JADX INFO: renamed from: x9.y5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11947y5 {
    /* JADX INFO: renamed from: a */
    public static final void m21330a(TextView textView, int i11, EnumC8074a maxFontScale) {
        AbstractC6405j.m14278f(textView, "<this>");
        AbstractC6405j.m14278f(maxFontScale, "maxFontScale");
        float f11 = textView.getResources().getConfiguration().fontScale;
        float fM17162a = maxFontScale.m17162a();
        if (f11 > fM17162a) {
            f11 = fM17162a;
        }
        textView.setTextSize(0, textView.getResources().getDimensionPixelSize(i11) * f11);
    }
}
