package com.sec.spac.shaded.google.protobuf;

import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.h2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3457h2 extends C3453g2 {

    /* JADX INFO: renamed from: c */
    public static final Method f19209c;

    static {
        Method method;
        try {
            method = String.class.getMethod("encodedLength", Charset.class);
        } catch (ReflectiveOperationException unused) {
            method = null;
        }
        f19209c = method;
    }

    @Override // com.sec.spac.shaded.google.protobuf.C3453g2
    /* JADX INFO: renamed from: n */
    public final int mo10566n(String str) {
        try {
            return ((Integer) f19209c.invoke(str, StandardCharsets.UTF_8)).intValue();
        } catch (ReflectiveOperationException e2) {
            throw new IllegalStateException(e2);
        }
    }
}
