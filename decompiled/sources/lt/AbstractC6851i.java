package lt;

import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: lt.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6851i {

    /* JADX INFO: renamed from: a */
    public static final int f29821a;

    static {
        String property;
        Integer numM21695p;
        try {
            property = System.getProperty("io.ktor.utils.io.".concat("max.copy.size"));
        } catch (SecurityException unused) {
            property = null;
        }
        f29821a = (property == null || (numM21695p = AbstractC12172v.m21695p(property)) == null) ? 500 : numM21695p.intValue();
    }
}
