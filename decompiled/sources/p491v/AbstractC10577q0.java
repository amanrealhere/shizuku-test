package p491v;

import android.graphics.Paint;
import android.widget.TextView;
import java.util.Objects;
import p367p5.C8164u0;

/* JADX INFO: renamed from: v.q0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10577q0 {

    /* JADX INFO: renamed from: a */
    public static final C8164u0 f42268a = new C8164u0(30);

    /* JADX INFO: renamed from: b */
    public static Paint f42269b;

    /* JADX INFO: renamed from: a */
    public static void m19868a(TextView textView, int i11, int i12, int i13, int i14) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i11, i12, i13, i14);
    }

    /* JADX INFO: renamed from: b */
    public static void m19869b(TextView textView, int[] iArr, int i11) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i11);
    }

    /* JADX INFO: renamed from: c */
    public static void m19870c(TextView textView, String str) {
        if (Objects.equals(textView.getFontVariationSettings(), str)) {
            textView.setFontVariationSettings("");
        }
        textView.setFontVariationSettings(str);
    }
}
