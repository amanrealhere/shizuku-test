package p578y9;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: y9.mc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12523mc {
    /* JADX INFO: renamed from: a */
    public static final Class m22039a(ClassLoader classLoader, String fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        try {
            return Class.forName(fqName, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
