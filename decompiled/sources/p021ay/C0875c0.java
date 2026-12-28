package p021ay;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ay.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0875c0 extends Error {
    public C0875c0() {
        super("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0875c0(String message) {
        super(message);
        AbstractC6405j.m14278f(message, "message");
    }
}
