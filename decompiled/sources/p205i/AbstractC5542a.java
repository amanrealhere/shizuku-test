package p205i;

import android.view.animation.PathInterpolator;

/* JADX INFO: renamed from: i.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5542a {

    /* JADX INFO: renamed from: a */
    public static final PathInterpolator f25412a;

    /* JADX INFO: renamed from: b */
    public static final PathInterpolator f25413b;

    /* JADX INFO: renamed from: c */
    public static final PathInterpolator f25414c;

    /* JADX INFO: renamed from: d */
    public static final PathInterpolator f25415d;

    static {
        new PathInterpolator(0.33f, 0.0f, 0.3f, 1.0f);
        f25412a = new PathInterpolator(0.33f, 0.0f, 0.2f, 1.0f);
        f25413b = new PathInterpolator(0.33f, 0.0f, 0.1f, 1.0f);
        f25414c = new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);
        f25415d = new PathInterpolator(0.17f, 0.17f, 0.2f, 1.0f);
        new PathInterpolator(0.17f, 0.17f, 0.3f, 1.0f);
    }
}
