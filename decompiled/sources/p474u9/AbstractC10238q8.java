package p474u9;

import android.content.Context;
import android.util.TypedValue;

/* JADX INFO: renamed from: u9.q8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10238q8 {
    /* JADX INFO: renamed from: a */
    public static TypedValue m19507a(Context context, int i11) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i11, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m19508b(Context context, int i11, boolean z9) {
        TypedValue typedValueM19507a = m19507a(context, i11);
        if (typedValueM19507a == null || typedValueM19507a.type != 18) {
            return z9;
        }
        return typedValueM19507a.data != 0;
    }
}
