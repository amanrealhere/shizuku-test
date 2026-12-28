package p522w9;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.reflect.KProperty;
import lv.AbstractC6917j2;
import lv.AbstractC6949u;
import mv.InterfaceC7353g;
import p224iv.InterfaceC5834c;
import p224iv.InterfaceC5840f;
import p224iv.InterfaceC5842g;
import p224iv.InterfaceC5848l;
import p224iv.InterfaceC5852p;

/* JADX INFO: renamed from: w9.jd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11133jd {
    /* JADX INFO: renamed from: a */
    public static final boolean m20430a(InterfaceC5834c interfaceC5834c) {
        InterfaceC7353g interfaceC7353gMo15097m;
        InterfaceC7353g interfaceC7353gMo15099p;
        if (interfaceC5834c instanceof InterfaceC5848l) {
            KProperty kProperty = (KProperty) interfaceC5834c;
            Field fieldM20470a = AbstractC11171ld.m20470a(kProperty);
            if (!(fieldM20470a != null ? fieldM20470a.isAccessible() : true)) {
                return false;
            }
            Method methodM20471b = AbstractC11171ld.m20471b(kProperty.mo11109b());
            if (!(methodM20471b != null ? methodM20471b.isAccessible() : true)) {
                return false;
            }
            Method methodM20471b2 = AbstractC11171ld.m20471b(((InterfaceC5848l) interfaceC5834c).mo11110c());
            if (!(methodM20471b2 != null ? methodM20471b2.isAccessible() : true)) {
                return false;
            }
        } else if (interfaceC5834c instanceof KProperty) {
            KProperty kProperty2 = (KProperty) interfaceC5834c;
            Field fieldM20470a2 = AbstractC11171ld.m20470a(kProperty2);
            if (!(fieldM20470a2 != null ? fieldM20470a2.isAccessible() : true)) {
                return false;
            }
            Method methodM20471b3 = AbstractC11171ld.m20471b(kProperty2.mo11109b());
            if (!(methodM20471b3 != null ? methodM20471b3.isAccessible() : true)) {
                return false;
            }
        } else if (interfaceC5834c instanceof InterfaceC5852p) {
            Field fieldM20470a3 = AbstractC11171ld.m20470a(((InterfaceC5852p) interfaceC5834c).getProperty());
            if (!(fieldM20470a3 != null ? fieldM20470a3.isAccessible() : true)) {
                return false;
            }
            Method methodM20471b4 = AbstractC11171ld.m20471b((InterfaceC5840f) interfaceC5834c);
            if (!(methodM20471b4 != null ? methodM20471b4.isAccessible() : true)) {
                return false;
            }
        } else if (interfaceC5834c instanceof InterfaceC5842g) {
            Field fieldM20470a4 = AbstractC11171ld.m20470a(((InterfaceC5842g) interfaceC5834c).getProperty());
            if (!(fieldM20470a4 != null ? fieldM20470a4.isAccessible() : true)) {
                return false;
            }
            Method methodM20471b5 = AbstractC11171ld.m20471b((InterfaceC5840f) interfaceC5834c);
            if (!(methodM20471b5 != null ? methodM20471b5.isAccessible() : true)) {
                return false;
            }
        } else {
            if (!(interfaceC5834c instanceof InterfaceC5840f)) {
                throw new UnsupportedOperationException("Unknown callable: " + interfaceC5834c + " (" + interfaceC5834c.getClass() + ')');
            }
            InterfaceC5840f interfaceC5840f = (InterfaceC5840f) interfaceC5834c;
            Method methodM20471b6 = AbstractC11171ld.m20471b(interfaceC5840f);
            if (!(methodM20471b6 != null ? methodM20471b6.isAccessible() : true)) {
                return false;
            }
            AbstractC6949u abstractC6949uM15085a = AbstractC6917j2.m15085a(interfaceC5834c);
            Object objMo15792b = (abstractC6949uM15085a == null || (interfaceC7353gMo15099p = abstractC6949uM15085a.mo15099p()) == null) ? null : interfaceC7353gMo15099p.mo15792b();
            AccessibleObject accessibleObject = objMo15792b instanceof AccessibleObject ? (AccessibleObject) objMo15792b : null;
            if (!(accessibleObject != null ? accessibleObject.isAccessible() : true)) {
                return false;
            }
            AbstractC6949u abstractC6949uM15085a2 = AbstractC6917j2.m15085a(interfaceC5840f);
            Member memberMo15792b = (abstractC6949uM15085a2 == null || (interfaceC7353gMo15097m = abstractC6949uM15085a2.mo15097m()) == null) ? null : interfaceC7353gMo15097m.mo15792b();
            Constructor constructor = memberMo15792b instanceof Constructor ? (Constructor) memberMo15792b : null;
            if (!(constructor != null ? constructor.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }
}
