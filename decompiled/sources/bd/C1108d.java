package bd;

import com.samsung.android.ocr.AbstractC2834b;
import gd.C5130a;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p119ed.AbstractC4227c;
import p474u9.AbstractC10195m7;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.InterfaceC13104h0;

/* JADX INFO: renamed from: bd.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1108d implements InterfaceC13104h0, Cloneable {

    /* JADX INFO: renamed from: c */
    public static final C1108d f4941c = new C1108d();

    /* JADX INFO: renamed from: a */
    public final List f4942a;

    /* JADX INFO: renamed from: b */
    public final List f4943b;

    public C1108d() {
        List list = Collections.EMPTY_LIST;
        this.f4942a = list;
        this.f4943b = list;
    }

    @Override // p610zc.InterfaceC13104h0
    /* JADX INFO: renamed from: a */
    public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
        Class rawType = c5130a.getRawType();
        boolean zM2774b = m2774b(rawType, true);
        boolean zM2774b2 = m2774b(rawType, false);
        if (zM2774b || zM2774b2) {
            return new C1107c(this, zM2774b2, zM2774b, c13107k, c5130a);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2774b(Class cls, boolean z9) {
        if (!z9 && !Enum.class.isAssignableFrom(cls)) {
            AbstractC10195m7 abstractC10195m7 = AbstractC4227c.f21357a;
            if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
                return true;
            }
        }
        Iterator it = (z9 ? this.f4942a : this.f4943b).iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
        return false;
    }

    public final Object clone() {
        try {
            return (C1108d) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }
}
