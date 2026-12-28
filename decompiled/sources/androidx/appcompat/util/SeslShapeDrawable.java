package androidx.appcompat.util;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p545x9.AbstractC11804m6;

/* JADX INFO: loaded from: classes.dex */
public class SeslShapeDrawable extends GradientDrawable {
    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        Method methodM21105d = AbstractC11804m6.m21105d(GradientDrawable.class, "setSmoothCorner", Boolean.TYPE);
        if (methodM21105d == null) {
            Log.w("SeslShapeDrawable", "This API is not supported by the platform.");
        } else {
            AbstractC11804m6.m21109h(this, methodM21105d, Boolean.TRUE);
        }
    }
}
