package p522w9;

import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: w9.ya */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11409ya {
    /* JADX INFO: renamed from: a */
    public static final int m20677a(int i11, String str) {
        String property;
        Integer numM21695p;
        try {
            property = System.getProperty("io.ktor.utils.io.".concat(str));
        } catch (SecurityException unused) {
            property = null;
        }
        return (property == null || (numM21695p = AbstractC12172v.m21695p(property)) == null) ? i11 : numM21695p.intValue();
    }
}
