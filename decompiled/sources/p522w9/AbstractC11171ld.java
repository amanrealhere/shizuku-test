package p522w9;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import lv.AbstractC6917j2;
import lv.AbstractC6939q1;
import lv.AbstractC6949u;
import mv.InterfaceC7353g;
import p224iv.InterfaceC5840f;

/* JADX INFO: renamed from: w9.ld */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11171ld {
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX INFO: renamed from: a */
    public static final Field m20470a(KProperty kProperty) {
        AbstractC6405j.m14278f(kProperty, "<this>");
        AbstractC6939q1 abstractC6939q1M15087c = AbstractC6917j2.m15087c(kProperty);
        if (abstractC6939q1M15087c != null) {
            return (Field) abstractC6939q1M15087c.f29979X.getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Method m20471b(InterfaceC5840f interfaceC5840f) {
        InterfaceC7353g interfaceC7353gMo15097m;
        AbstractC6405j.m14278f(interfaceC5840f, "<this>");
        AbstractC6949u abstractC6949uM15085a = AbstractC6917j2.m15085a(interfaceC5840f);
        Member memberMo15792b = (abstractC6949uM15085a == null || (interfaceC7353gMo15097m = abstractC6949uM15085a.mo15097m()) == null) ? null : interfaceC7353gMo15097m.mo15792b();
        if (memberMo15792b instanceof Method) {
            return (Method) memberMo15792b;
        }
        return null;
    }
}
