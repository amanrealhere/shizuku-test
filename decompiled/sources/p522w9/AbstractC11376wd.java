package p522w9;

import java.io.IOException;
import kotlin.jvm.internal.AbstractC6405j;
import p403qr.C8677w1;
import p403qr.EnumC8665s1;

/* JADX INFO: renamed from: w9.wd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11376wd {
    /* JADX INFO: renamed from: a */
    public static final boolean m20633a(Throwable cause) {
        AbstractC6405j.m14278f(cause, "cause");
        if (cause instanceof IOException) {
            return true;
        }
        if (cause instanceof C8677w1) {
            EnumC8665s1 enumC8665s1 = ((C8677w1) cause).f36480a.f36460a;
            AbstractC6405j.m14277e(enumC8665s1, "getCode(...)");
            return enumC8665s1 == EnumC8665s1.UNAVAILABLE || enumC8665s1 == EnumC8665s1.DEADLINE_EXCEEDED;
        }
        Throwable cause2 = cause.getCause();
        if (cause2 != null) {
            return m20633a(cause2);
        }
        return false;
    }
}
