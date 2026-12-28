package com.sec.spac.shaded.google.protobuf;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.b2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3433b2 implements PrivilegedExceptionAction {
    /* JADX INFO: renamed from: a */
    public static Unsafe m10445a() throws IllegalAccessException {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        return null;
    }

    @Override // java.security.PrivilegedExceptionAction
    public final /* bridge */ /* synthetic */ Object run() {
        return m10445a();
    }
}
