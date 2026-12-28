package p295lx;

import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import mx.C7398f;
import p086d7.C3950h;
import p432rv.InterfaceC9224s0;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: lx.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6989g0 extends AbstractC7007p0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30066a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f30067b;

    /* JADX INFO: renamed from: c */
    public final Object f30068c;

    public C6989g0(AbstractC7022x abstractC7022x, EnumC6981c1 enumC6981c1) {
        if (enumC6981c1 == null) {
            m15196e(0);
            throw null;
        }
        if (abstractC7022x == null) {
            m15196e(1);
            throw null;
        }
        this.f30067b = enumC6981c1;
        this.f30068c = abstractC7022x;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m15196e(int i11) {
        String str = (i11 == 4 || i11 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 4 || i11 == 5) ? 2 : 3];
        switch (i11) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i11 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i11 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i11 == 3) {
            objArr[2] = "replaceType";
        } else if (i11 != 4 && i11 != 5) {
            if (i11 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p295lx.AbstractC7007p0
    /* JADX INFO: renamed from: a */
    public final EnumC6981c1 mo15189a() {
        switch (this.f30066a) {
            case 0:
                return EnumC6981c1.OUT_VARIANCE;
            default:
                EnumC6981c1 enumC6981c1 = (EnumC6981c1) this.f30067b;
                if (enumC6981c1 != null) {
                    return enumC6981c1;
                }
                m15196e(4);
                throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p295lx.AbstractC7007p0
    /* JADX INFO: renamed from: b */
    public final AbstractC7022x mo15190b() {
        switch (this.f30066a) {
            case 0:
                return (AbstractC7022x) this.f30068c.getValue();
            default:
                AbstractC7022x abstractC7022x = (AbstractC7022x) this.f30068c;
                if (abstractC7022x != null) {
                    return abstractC7022x;
                }
                m15196e(5);
                throw null;
        }
    }

    @Override // p295lx.AbstractC7007p0
    /* JADX INFO: renamed from: c */
    public final boolean mo15191c() {
        switch (this.f30066a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // p295lx.AbstractC7007p0
    /* JADX INFO: renamed from: d */
    public final AbstractC7007p0 mo15192d(C7398f kotlinTypeRefiner) {
        switch (this.f30066a) {
            case 0:
                AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
                return this;
            default:
                if (kotlinTypeRefiner == null) {
                    m15196e(6);
                    throw null;
                }
                EnumC6981c1 enumC6981c1 = (EnumC6981c1) this.f30067b;
                AbstractC7022x type = (AbstractC7022x) this.f30068c;
                kotlinTypeRefiner.getClass();
                AbstractC6405j.m14278f(type, "type");
                return new C6989g0(type, enumC6981c1);
        }
    }

    public C6989g0(InterfaceC9224s0 typeParameter) {
        AbstractC6405j.m14278f(typeParameter, "typeParameter");
        this.f30067b = typeParameter;
        this.f30068c = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C3950h(20, this));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6989g0(AbstractC7022x abstractC7022x) {
        this(abstractC7022x, EnumC6981c1.INVARIANT);
        if (abstractC7022x != null) {
        } else {
            m15196e(2);
            throw null;
        }
    }
}
