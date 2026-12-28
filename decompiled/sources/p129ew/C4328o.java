package p129ew;

import kotlin.jvm.internal.AbstractC6405j;
import o00.AbstractC7729g0;
import p159fx.C4907c;
import p159fx.InterfaceC4908d;
import p295lx.AbstractC7022x;
import p432rv.AbstractC9217p;
import p432rv.C9218p0;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9207k;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9215o;
import p488uv.AbstractC10426b0;
import p565xw.AbstractC12138e;

/* JADX INFO: renamed from: ew.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C4328o {

    /* JADX INFO: renamed from: a */
    public final AbstractC7729g0 f21621a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21622b;

    public C4328o(AbstractC7729g0 delegate, int i11) {
        this.f21622b = i11;
        AbstractC6405j.m14278f(delegate, "delegate");
        this.f21621a = delegate;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0222 A[ADDED_TO_REGION, LOOP:1: B:120:0x0222->B:132:0x0253, LOOP_START, PHI: r8
      0x0222: PHI (r8v5 rv.l) = (r8v0 rv.l), (r8v6 rv.l) binds: [B:118:0x021f, B:132:0x0253] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:121:0x0224  */
    /* JADX WARN: Code duplicated, block: B:123:0x0227  */
    /* JADX WARN: Code duplicated, block: B:132:0x0253 A[LOOP:1: B:120:0x0222->B:132:0x0253, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:158:0x0251 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x022b A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [rv.l] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r7v0, types: [rv.l, rv.o] */
    /* JADX WARN: Type inference failed for: r7v7, types: [rv.l] */
    /* JADX WARN: Type inference failed for: r7v8, types: [rv.l] */
    /* JADX WARN: Type inference failed for: r7v9, types: [rv.l] */
    /* JADX INFO: renamed from: a */
    public final boolean m11787a(InterfaceC4908d interfaceC4908d, InterfaceC9215o interfaceC9215o, InterfaceC9209l interfaceC9209l) {
        InterfaceC9209l interfaceC9209lM21574i;
        InterfaceC9196f interfaceC9196f;
        switch (this.f21622b) {
            case 0:
                if (interfaceC9209l != null) {
                    return AbstractC4329p.m11790c(interfaceC9215o, interfaceC9209l);
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1", "isVisible"));
            case 1:
                if (interfaceC9209l != null) {
                    return AbstractC4329p.m11789b(interfaceC4908d, interfaceC9215o, interfaceC9209l);
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2", "isVisible"));
            case 2:
                if (interfaceC9209l != null) {
                    return AbstractC4329p.m11789b(interfaceC4908d, interfaceC9215o, interfaceC9209l);
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3", "isVisible"));
            case 3:
                if (interfaceC9209l == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1", "isVisible"));
                }
                if (AbstractC12138e.m21583r(interfaceC9215o) && AbstractC12138e.m21571f(interfaceC9209l) != C9218p0.f38095b) {
                    return AbstractC9217p.m18468d(interfaceC9215o, interfaceC9209l);
                }
                if (interfaceC9215o instanceof InterfaceC9207k) {
                    ((InterfaceC9207k) interfaceC9215o).mo14041j();
                }
                while (interfaceC9215o != 0) {
                    interfaceC9215o = interfaceC9215o.mo14041j();
                    if (((interfaceC9215o instanceof InterfaceC9196f) && !AbstractC12138e.m21577l(interfaceC9215o)) || (interfaceC9215o instanceof InterfaceC9197f0)) {
                        if (interfaceC9215o != 0) {
                            while (interfaceC9209l != null) {
                                if (interfaceC9215o != interfaceC9209l) {
                                    if (interfaceC9209l instanceof InterfaceC9197f0) {
                                        interfaceC9209l = interfaceC9209l.mo14041j();
                                    } else if ((interfaceC9215o instanceof InterfaceC9197f0) || !((AbstractC10426b0) ((InterfaceC9197f0) interfaceC9215o)).f41696f.equals(((AbstractC10426b0) ((InterfaceC9197f0) interfaceC9209l)).f41696f) || !AbstractC12138e.m21569d(interfaceC9209l).equals(AbstractC12138e.m21569d(interfaceC9215o))) {
                                    }
                                }
                                return true;
                            }
                        }
                        return false;
                    }
                }
                if (interfaceC9215o != 0) {
                    while (interfaceC9209l != null) {
                        if (interfaceC9215o != interfaceC9209l) {
                            if (interfaceC9209l instanceof InterfaceC9197f0) {
                                interfaceC9209l = interfaceC9209l.mo14041j();
                            } else if (interfaceC9215o instanceof InterfaceC9197f0) {
                            }
                        }
                        return true;
                    }
                }
                return false;
            case 4:
                if (interfaceC9209l == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2", "isVisible"));
                }
                if (AbstractC9217p.f38080a.m11787a(interfaceC4908d, interfaceC9215o, interfaceC9209l)) {
                    if (interfaceC4908d == AbstractC9217p.f38091l) {
                        return true;
                    }
                    if (interfaceC4908d != AbstractC9217p.f38090k && (interfaceC9209lM21574i = AbstractC12138e.m21574i(interfaceC9215o, InterfaceC9196f.class, true)) != null && (interfaceC4908d instanceof C4907c)) {
                        return ((C4907c) interfaceC4908d).f23357a.mo16224a().equals(interfaceC9209lM21574i.mo16224a());
                    }
                }
                return false;
            case 5:
                if (interfaceC9209l == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3", "isVisible"));
                }
                InterfaceC9196f interfaceC9196f2 = (InterfaceC9196f) AbstractC12138e.m21574i(interfaceC9215o, InterfaceC9196f.class, true);
                InterfaceC9196f interfaceC9196f3 = (InterfaceC9196f) AbstractC12138e.m21574i(interfaceC9209l, InterfaceC9196f.class, false);
                if (interfaceC9196f3 != null) {
                    if (interfaceC9196f2 != null && AbstractC12138e.m21577l(interfaceC9196f2) && (interfaceC9196f = (InterfaceC9196f) AbstractC12138e.m21574i(interfaceC9196f2, InterfaceC9196f.class, true)) != null && AbstractC12138e.m21582q(interfaceC9196f3.mo14055n(), interfaceC9196f.mo16224a())) {
                        return true;
                    }
                    ?? M21584s = interfaceC9215o instanceof InterfaceC9190d ? AbstractC12138e.m21584s((InterfaceC9190d) interfaceC9215o) : interfaceC9215o;
                    InterfaceC9196f interfaceC9196f4 = (InterfaceC9196f) AbstractC12138e.m21574i(M21584s, InterfaceC9196f.class, true);
                    if (interfaceC9196f4 != null) {
                        if (AbstractC12138e.m21582q(interfaceC9196f3.mo14055n(), interfaceC9196f4.mo16224a()) && interfaceC4908d != AbstractC9217p.f38092m) {
                            if (!(M21584s instanceof InterfaceC9190d) || (M21584s instanceof InterfaceC9207k) || interfaceC4908d == AbstractC9217p.f38091l) {
                                return true;
                            }
                            if (interfaceC4908d != AbstractC9217p.f38090k && interfaceC4908d != null) {
                                AbstractC7022x type = interfaceC4908d.getType();
                                if (AbstractC12138e.m21582q(type, interfaceC9196f3)) {
                                    return true;
                                }
                                type.mo15131s0();
                            }
                        }
                        return m11787a(interfaceC4908d, interfaceC9215o, interfaceC9196f3.mo14041j());
                    }
                }
                return false;
            case 6:
                if (interfaceC9209l == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4", "isVisible"));
                }
                if (!AbstractC12138e.m21569d(interfaceC9209l).mo16226f0(AbstractC12138e.m21569d(interfaceC9215o))) {
                    return false;
                }
                AbstractC9217p.f38093n.getClass();
                return true;
            case 7:
                if (interfaceC9209l != null) {
                    return true;
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5", "isVisible"));
            case 8:
                if (interfaceC9209l == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6", "isVisible"));
                }
                throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
            case 9:
                if (interfaceC9209l == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7", "isVisible"));
                }
                throw new IllegalStateException("Visibility is unknown yet");
            case 10:
                if (interfaceC9209l != null) {
                    return false;
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8", "isVisible"));
            default:
                if (interfaceC9209l != null) {
                    return false;
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9", "isVisible"));
        }
    }

    public final String toString() {
        return this.f21621a.mo16353g();
    }
}
