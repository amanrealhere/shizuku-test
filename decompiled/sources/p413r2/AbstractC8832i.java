package p413r2;

import android.text.TextPaint;
import com.samsung.android.sdk.cover.ScoverState;

/* JADX INFO: renamed from: r2.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8832i {

    /* JADX INFO: renamed from: a */
    public static final C8833j f36841a = new C8833j(false);

    /* JADX INFO: renamed from: a */
    public static final void m18078a(TextPaint textPaint, float f11) {
        if (Float.isNaN(f11)) {
            return;
        }
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        textPaint.setAlpha(Math.round(f11 * ScoverState.TYPE_NFC_SMART_COVER));
    }
}
