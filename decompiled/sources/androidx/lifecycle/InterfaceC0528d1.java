package androidx.lifecycle;

import kotlin.reflect.KClass;
import p541x4.C11613c;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: androidx.lifecycle.d1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0528d1 {
    /* JADX INFO: renamed from: a */
    default AbstractC0522b1 mo1337a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    /* JADX INFO: renamed from: b */
    default AbstractC0522b1 mo1497b(KClass kClass, C11613c c11613c) {
        return mo1491c(AbstractC12670uf.m22192b(kClass), c11613c);
    }

    /* JADX INFO: renamed from: c */
    default AbstractC0522b1 mo1491c(Class cls, C11613c c11613c) {
        return mo1337a(cls);
    }
}
