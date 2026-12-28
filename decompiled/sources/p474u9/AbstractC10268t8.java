package p474u9;

import android.content.res.Configuration;
import android.graphics.Typeface;
import p545x9.AbstractC11660a6;

/* JADX INFO: renamed from: u9.t8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10268t8 {
    /* JADX INFO: renamed from: a */
    public static Typeface m19539a(Configuration configuration, Typeface typeface) {
        int i11 = configuration.fontWeightAdjustment;
        if (i11 == Integer.MAX_VALUE || i11 == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, AbstractC11660a6.m20947b(typeface.getWeight() + configuration.fontWeightAdjustment, 1, 1000), typeface.isItalic());
    }
}
