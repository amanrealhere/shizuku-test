package p578y9;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: y9.nd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12542nd {
    /* JADX INFO: renamed from: a */
    public static final boolean m22065a(String str) {
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (AbstractC6405j.m14279g(cCharAt, 128) >= 0 || Character.isLetter(cCharAt)) {
                return true;
            }
        }
        return false;
    }
}
