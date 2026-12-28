package p511vw;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: vw.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C10838o {

    /* JADX INFO: renamed from: a */
    public final AbstractC10811a f43162a;

    /* JADX INFO: renamed from: b */
    public final Object f43163b;

    /* JADX INFO: renamed from: c */
    public final AbstractC10811a f43164c;

    /* JADX INFO: renamed from: d */
    public final C10837n f43165d;

    /* JADX INFO: renamed from: e */
    public final Method f43166e;

    public C10838o(AbstractC10811a abstractC10811a, Object obj, AbstractC10811a abstractC10811a2, C10837n c10837n, Class cls) {
        if (abstractC10811a == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
        if (c10837n.f43160b == EnumC10834l0.MESSAGE && abstractC10811a2 == null) {
            throw new IllegalArgumentException("Null messageDefaultInstance");
        }
        this.f43162a = abstractC10811a;
        this.f43163b = obj;
        this.f43164c = abstractC10811a2;
        this.f43165d = c10837n;
        if (!InterfaceC10840q.class.isAssignableFrom(cls)) {
            this.f43166e = null;
            return;
        }
        try {
            this.f43166e = cls.getMethod("valueOf", Integer.TYPE);
        } catch (NoSuchMethodException e2) {
            String name = cls.getName();
            throw new RuntimeException(AbstractC6317a.m14170n(new StringBuilder(name.length() + 52), "Generated message class \"", name, "\" missing method \"valueOf\"."), e2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Object m20218a(Object obj) {
        if (this.f43165d.f43160b.m20209a() != EnumC10836m0.ENUM) {
            return obj;
        }
        try {
            return this.f43166e.invoke(null, (Integer) obj);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m20219b(Object obj) {
        return this.f43165d.f43160b.m20209a() == EnumC10836m0.ENUM ? Integer.valueOf(((InterfaceC10840q) obj).mo17401a()) : obj;
    }
}
