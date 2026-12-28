package p275l2;

import android.graphics.text.LineBreakConfig;
import android.text.StaticLayout;

/* JADX INFO: renamed from: l2.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6538o {
    /* JADX INFO: renamed from: a */
    public static final boolean m14576a(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    /* JADX INFO: renamed from: b */
    public static final void m14577b(StaticLayout.Builder builder, int i11, int i12) {
        builder.setLineBreakConfig(new LineBreakConfig.Builder().setLineBreakStyle(i11).setLineBreakWordStyle(i12).build());
    }
}
