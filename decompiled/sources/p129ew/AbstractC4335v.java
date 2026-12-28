package p129ew;

import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10469b;
import p489uw.C10470c;
import p545x9.AbstractC11723f9;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12620s1;

/* JADX INFO: renamed from: ew.v */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4335v {

    /* JADX INFO: renamed from: a */
    public static final C10470c f21640a;

    /* JADX INFO: renamed from: b */
    public static final C10469b f21641b;

    static {
        C10470c c10470c = new C10470c("kotlin.jvm.JvmField");
        f21640a = c10470c;
        AbstractC12620s1.m22154b(c10470c);
        AbstractC12620s1.m22154b(new C10470c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f21641b = AbstractC12620s1.m22153a("kotlin/jvm/internal/RepeatableContainer", false);
    }

    /* JADX INFO: renamed from: a */
    public static final String m11791a(String propertyName) {
        AbstractC6405j.m14278f(propertyName, "propertyName");
        if (m11793c(propertyName)) {
            return propertyName;
        }
        return "get" + AbstractC11723f9.m21015a(propertyName);
    }

    /* JADX INFO: renamed from: b */
    public static final String m11792b(String str) {
        String strM21015a;
        StringBuilder sb2 = new StringBuilder("set");
        if (m11793c(str)) {
            strM21015a = str.substring(2);
            AbstractC6405j.m14277e(strM21015a, "substring(...)");
        } else {
            strM21015a = AbstractC11723f9.m21015a(str);
        }
        sb2.append(strM21015a);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m11793c(String name) {
        AbstractC6405j.m14278f(name, "name");
        if (AbstractC12172v.m21694o(name, "is", false) && name.length() != 2) {
            char cCharAt = name.charAt(2);
            if (AbstractC6405j.m14279g(97, cCharAt) > 0 || AbstractC6405j.m14279g(cCharAt, 122) > 0) {
                return true;
            }
        }
        return false;
    }
}
