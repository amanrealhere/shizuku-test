package p295lx;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.ocr.MOCRLang;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mx.C7401i;
import p250jw.C6207i;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p360ox.InterfaceC8067i;
import p408qx.C8727b;
import p408qx.C8729d;
import p432rv.InterfaceC9224s0;
import p490ux.AbstractC10488k;
import p545x9.AbstractC11685c7;
import p545x9.AbstractC11732g6;
import p596yw.InterfaceC12894b;
import sv.C9543i;
import sv.C9546l;
import sv.InterfaceC9535a;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: lx.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7021w0 implements InterfaceC8067i {

    /* JADX INFO: renamed from: b */
    public static final C7021w0 f30117b = new C7021w0(AbstractC7013s0.f30105a);

    /* JADX INFO: renamed from: a */
    public final AbstractC7013s0 f30118a;

    public C7021w0(AbstractC7013s0 abstractC7013s0) {
        this.f30118a = abstractC7013s0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m15214a(int i11) {
        String str;
        int i12;
        if (i11 != 1 && i11 != 2 && i11 != 8 && i11 != 34 && i11 != 37) {
            switch (i11) {
                default:
                    switch (i11) {
                        default:
                            switch (i11) {
                                default:
                                    switch (i11) {
                                        case MOCRLang.KOREAN /* 40 */:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 1 && i11 != 2 && i11 != 8 && i11 != 34 && i11 != 37) {
            switch (i11) {
                case 11:
                case 12:
                case 13:
                    i12 = 2;
                    break;
                default:
                    switch (i11) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            i12 = 2;
                            break;
                        default:
                            switch (i11) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    i12 = 2;
                                    break;
                                default:
                                    switch (i11) {
                                        case MOCRLang.KOREAN /* 40 */:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                                            i12 = 2;
                                            break;
                                        default:
                                            i12 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i12 = 2;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = "context";
                break;
            case 7:
            default:
                objArr[0] = "substitution";
                break;
            case 9:
            case 14:
                objArr[0] = "type";
                break;
            case 10:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case 33:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
        }
        if (i11 == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i11 == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i11 == 8) {
            objArr[1] = "getSubstitution";
        } else if (i11 == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i11 != 37) {
            switch (i11) {
                case 11:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i11) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i11) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i11) {
                                        case MOCRLang.KOREAN /* 40 */:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "combine";
        }
        switch (i11) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 5:
            case 6:
            default:
                objArr[2] = "create";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case 9:
            case 10:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case 33:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 2 && i11 != 8 && i11 != 34 && i11 != 37) {
            switch (i11) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i11) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i11) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i11) {
                                        case MOCRLang.KOREAN /* 40 */:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static EnumC6981c1 m15215b(EnumC6981c1 enumC6981c1, EnumC6981c1 enumC6981c2) {
        if (enumC6981c1 == null) {
            m15214a(38);
            throw null;
        }
        if (enumC6981c2 == null) {
            m15214a(39);
            throw null;
        }
        EnumC6981c1 enumC6981c3 = EnumC6981c1.INVARIANT;
        if (enumC6981c1 == enumC6981c3) {
            if (enumC6981c2 != null) {
                return enumC6981c2;
            }
            m15214a(40);
            throw null;
        }
        if (enumC6981c2 == enumC6981c3) {
            if (enumC6981c1 != null) {
                return enumC6981c1;
            }
            m15214a(41);
            throw null;
        }
        if (enumC6981c1 == enumC6981c2) {
            if (enumC6981c2 != null) {
                return enumC6981c2;
            }
            m15214a(42);
            throw null;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + enumC6981c1 + "' and projection kind '" + enumC6981c2 + "' cannot be combined");
    }

    /* JADX INFO: renamed from: c */
    public static EnumC7019v0 m15216c(EnumC6981c1 enumC6981c1, EnumC6981c1 enumC6981c2) {
        EnumC6981c1 enumC6981c3 = EnumC6981c1.IN_VARIANCE;
        if (enumC6981c1 == enumC6981c3 && enumC6981c2 == EnumC6981c1.OUT_VARIANCE) {
            return EnumC7019v0.OUT_IN_IN_POSITION;
        }
        return (enumC6981c1 == EnumC6981c1.OUT_VARIANCE && enumC6981c2 == enumC6981c3) ? EnumC7019v0.IN_IN_OUT_POSITION : EnumC7019v0.NO_CONFLICT;
    }

    /* JADX INFO: renamed from: d */
    public static C7021w0 m15217d(AbstractC7022x abstractC7022x) {
        if (abstractC7022x == null) {
            m15214a(6);
            throw null;
        }
        return new C7021w0(AbstractC7003n0.f30094b.m15184g(abstractC7022x.mo15168i0(), abstractC7022x.mo15166R()));
    }

    /* JADX INFO: renamed from: e */
    public static C7021w0 m15218e(AbstractC7013s0 abstractC7013s0, AbstractC7013s0 abstractC7013s1) {
        if (abstractC7013s0 == null) {
            m15214a(3);
            throw null;
        }
        if (abstractC7013s1 == null) {
            m15214a(4);
            throw null;
        }
        if (abstractC7013s0.mo15198e()) {
            abstractC7013s0 = abstractC7013s1;
        } else if (!abstractC7013s1.mo15198e()) {
            abstractC7013s0 = new C7006p(abstractC7013s0, abstractC7013s1);
        }
        return new C7021w0(abstractC7013s0);
    }

    /* JADX INFO: renamed from: h */
    public static String m15219h(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th2) {
            if (AbstractC10488k.m19788i(th2)) {
                throw th2;
            }
            return "[Exception while computing toString(): " + th2 + "]";
        }
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC7013s0 m15220f() {
        AbstractC7013s0 abstractC7013s0 = this.f30118a;
        if (abstractC7013s0 != null) {
            return abstractC7013s0;
        }
        m15214a(8);
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC7022x m15221g(AbstractC7022x abstractC7022x, EnumC6981c1 enumC6981c1) {
        if (abstractC7022x == null) {
            m15214a(9);
            throw null;
        }
        if (enumC6981c1 == null) {
            m15214a(10);
            throw null;
        }
        if (this.f30118a.mo15198e()) {
            return abstractC7022x;
        }
        try {
            AbstractC7022x abstractC7022xMo15190b = m15223j(new C6989g0(abstractC7022x, enumC6981c1), null, 0).mo15190b();
            if (abstractC7022xMo15190b != null) {
                return abstractC7022xMo15190b;
            }
            m15214a(12);
            throw null;
        } catch (C7017u0 e2) {
            return C7694l.m16251c(EnumC7693k.UNABLE_TO_SUBSTITUTE_TYPE, e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC7022x m15222i(AbstractC7022x abstractC7022x, EnumC6981c1 enumC6981c1) {
        if (abstractC7022x == null) {
            m15214a(14);
            throw null;
        }
        if (enumC6981c1 == null) {
            m15214a(15);
            throw null;
        }
        AbstractC7007p0 c6989g0 = new C6989g0(m15220f().mo15211f(abstractC7022x, enumC6981c1), enumC6981c1);
        AbstractC7013s0 abstractC7013s0 = this.f30118a;
        if (!abstractC7013s0.mo15198e()) {
            try {
                c6989g0 = m15223j(c6989g0, null, 0);
            } catch (C7017u0 unused) {
                c6989g0 = null;
            }
        }
        if (abstractC7013s0.mo15197a() || abstractC7013s0.mo15209b()) {
            boolean zMo15209b = abstractC7013s0.mo15209b();
            if (c6989g0 == null) {
                c6989g0 = null;
            } else if (!c6989g0.mo15191c()) {
                AbstractC7022x abstractC7022xMo15190b = c6989g0.mo15190b();
                AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
                if (AbstractC7027z0.m15228c(abstractC7022xMo15190b, C8727b.f36608a, null)) {
                    EnumC6981c1 enumC6981c1Mo15189a = c6989g0.mo15189a();
                    AbstractC6405j.m14277e(enumC6981c1Mo15189a, "getProjectionKind(...)");
                    if (enumC6981c1Mo15189a == EnumC6981c1.OUT_VARIANCE) {
                        c6989g0 = new C6989g0((AbstractC7022x) AbstractC11685c7.m20964a(abstractC7022xMo15190b).f36607b, enumC6981c1Mo15189a);
                    } else if (zMo15209b) {
                        c6989g0 = new C6989g0((AbstractC7022x) AbstractC11685c7.m20964a(abstractC7022xMo15190b).f36606a, enumC6981c1Mo15189a);
                    } else {
                        C8729d c8729d = new C8729d();
                        C7021w0 c7021w0 = new C7021w0(c8729d);
                        if (!c8729d.mo15198e()) {
                            try {
                                c6989g0 = c7021w0.m15223j(c6989g0, null, 0);
                            } catch (C7017u0 unused2) {
                                c6989g0 = null;
                            }
                        }
                    }
                }
            }
        }
        if (c6989g0 == null) {
            return null;
        }
        return c6989g0.mo15190b();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:103:0x0202  */
    /* JADX WARN: Code duplicated, block: B:106:0x0218  */
    /* JADX WARN: Code duplicated, block: B:108:0x0220  */
    /* JADX WARN: Code duplicated, block: B:109:0x0223  */
    /* JADX WARN: Code duplicated, block: B:111:0x0226  */
    /* JADX WARN: Code duplicated, block: B:112:0x0229  */
    /* JADX WARN: Code duplicated, block: B:114:0x022c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0230  */
    /* JADX WARN: Code duplicated, block: B:119:0x0238  */
    /* JADX WARN: Code duplicated, block: B:120:0x0247  */
    /* JADX WARN: Code duplicated, block: B:125:0x026a  */
    /* JADX WARN: Code duplicated, block: B:137:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:139:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:143:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:158:0x02ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0131  */
    /* JADX WARN: Code duplicated, block: B:62:0x0142  */
    /* JADX WARN: Code duplicated, block: B:64:0x0152  */
    /* JADX WARN: Code duplicated, block: B:66:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x015f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0173  */
    /* JADX WARN: Code duplicated, block: B:74:0x0183  */
    /* JADX WARN: Code duplicated, block: B:75:0x0186  */
    /* JADX WARN: Code duplicated, block: B:80:0x0190  */
    /* JADX WARN: Code duplicated, block: B:83:0x0197 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x0198 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x019a  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ea  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: j */
    public final AbstractC7007p0 m15223j(AbstractC7007p0 abstractC7007p0, InterfaceC9224s0 interfaceC9224s0, int i11) throws C7017u0 {
        AbstractC7022x abstractC7022xMo15190b;
        EnumC6981c1 enumC6981c1Mo15189a;
        AbstractC6978b1 abstractC6978b1Mo15131s0;
        C6973a c6973a;
        AbstractC6977b0 abstractC6977b0;
        List parameters;
        List newArguments;
        ArrayList arrayList;
        boolean z9;
        AbstractC7022x abstractC7022xM15155q;
        InterfaceC9224s0 interfaceC9224s1;
        AbstractC7007p0 abstractC7007p1;
        AbstractC7007p0 abstractC7007p0M15223j;
        int i12;
        C7021w0 c7021w0;
        C7016u c7016u;
        EnumC7019v0 enumC7019v0M15216c;
        InterfaceC9535a interfaceC9535aMo15131s0;
        InterfaceC6996k interfaceC6996k;
        AbstractC7022x abstractC7022xM15233h;
        InterfaceC9542h interfaceC9542hMo15210c;
        int i13;
        AbstractC7022x abstractC7022xM15222i = null;
        if (abstractC7007p0 == null) {
            m15214a(18);
            throw null;
        }
        AbstractC7013s0 abstractC7013s0 = this.f30118a;
        if (i11 > 100) {
            throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + m15219h(abstractC7007p0) + "; substitution: " + m15219h(abstractC7013s0));
        }
        if (!abstractC7007p0.mo15191c()) {
            AbstractC7022x abstractC7022xMo15190b2 = abstractC7007p0.mo15190b();
            if (abstractC7022xMo15190b2 instanceof InterfaceC6975a1) {
                InterfaceC6975a1 interfaceC6975a1 = (InterfaceC6975a1) abstractC7022xMo15190b2;
                AbstractC6978b1 abstractC6978b1Mo15125P = interfaceC6975a1.mo15125P();
                AbstractC7022x abstractC7022xMo15126l = interfaceC6975a1.mo15126l();
                AbstractC7007p0 abstractC7007p0M15223j2 = m15223j(new C6989g0(abstractC6978b1Mo15125P, abstractC7007p0.mo15189a()), interfaceC9224s0, i11 + 1);
                if (abstractC7007p0M15223j2.mo15191c()) {
                    return abstractC7007p0M15223j2;
                }
                return new C6989g0(AbstractC6979c.m15138H(abstractC7007p0M15223j2.mo15190b().mo15131s0(), m15222i(abstractC7022xMo15126l, abstractC7007p0.mo15189a())), abstractC7007p0M15223j2.mo15189a());
            }
            AbstractC6405j.m14278f(abstractC7022xMo15190b2, "<this>");
            abstractC7022xMo15190b2.mo15131s0();
            if (!(abstractC7022xMo15190b2.mo15131s0() instanceof C6207i)) {
                AbstractC7007p0 abstractC7007p0Mo14011d = abstractC7013s0.mo14011d(abstractC7022xMo15190b2);
                if (abstractC7007p0Mo14011d == null) {
                    abstractC7007p0Mo14011d = null;
                } else if (abstractC7022xMo15190b2.getAnnotations().mo13018n(AbstractC8046p.f34086y)) {
                    InterfaceC7001m0 interfaceC7001m0Mo15168i0 = abstractC7007p0Mo14011d.mo15190b().mo15168i0();
                    if (interfaceC7001m0Mo15168i0 instanceof C7401i) {
                        AbstractC7007p0 abstractC7007p2 = ((C7401i) interfaceC7001m0Mo15168i0).f31026a;
                        EnumC6981c1 enumC6981c1Mo15189a2 = abstractC7007p2.mo15189a();
                        EnumC7019v0 enumC7019v0M15216c2 = m15216c(abstractC7007p0.mo15189a(), enumC6981c1Mo15189a2);
                        EnumC7019v0 enumC7019v0 = EnumC7019v0.OUT_IN_IN_POSITION;
                        if (enumC7019v0M15216c2 == enumC7019v0) {
                            abstractC7007p0Mo14011d = new C6989g0(abstractC7007p2.mo15190b());
                        } else if (interfaceC9224s0 != null && m15216c(interfaceC9224s0.mo18457G(), enumC6981c1Mo15189a2) == enumC7019v0) {
                            abstractC7007p0Mo14011d = new C6989g0(abstractC7007p2.mo15190b());
                        }
                    }
                }
                EnumC6981c1 enumC6981c1Mo15189a3 = abstractC7007p0.mo15189a();
                if (abstractC7007p0Mo14011d == null && AbstractC6979c.m15150l(abstractC7022xMo15190b2)) {
                    InterfaceC9535a interfaceC9535aMo15131s1 = abstractC7022xMo15190b2.mo15131s0();
                    InterfaceC6996k interfaceC6996k2 = interfaceC9535aMo15131s1 instanceof InterfaceC6996k ? (InterfaceC6996k) interfaceC9535aMo15131s1 : null;
                    if (!(interfaceC6996k2 != null ? interfaceC6996k2.mo15202I() : false)) {
                        AbstractC7010r abstractC7010r = (AbstractC7010r) abstractC7022xMo15190b2.mo15131s0();
                        AbstractC6977b0 abstractC6977b1 = abstractC7010r.f30102c;
                        AbstractC6977b0 abstractC6977b2 = abstractC7010r.f30101b;
                        int i14 = i11 + 1;
                        AbstractC7007p0 abstractC7007p0M15223j3 = m15223j(new C6989g0(abstractC6977b2, enumC6981c1Mo15189a3), interfaceC9224s0, i14);
                        AbstractC7007p0 abstractC7007p0M15223j4 = m15223j(new C6989g0(abstractC6977b1, enumC6981c1Mo15189a3), interfaceC9224s0, i14);
                        EnumC6981c1 enumC6981c1Mo15189a4 = abstractC7007p0M15223j3.mo15189a();
                        if (abstractC7007p0M15223j3.mo15190b() != abstractC6977b2 || abstractC7007p0M15223j4.mo15190b() != abstractC6977b1) {
                            return new C6989g0(AbstractC6979c.m15144f(AbstractC6979c.m15140b(abstractC7007p0M15223j3.mo15190b()), AbstractC6979c.m15140b(abstractC7007p0M15223j4.mo15190b())), enumC6981c1Mo15189a4);
                        }
                    } else if (!AbstractC8039i.m17070E(abstractC7022xMo15190b2)) {
                        if (abstractC7007p0Mo14011d != null) {
                            enumC7019v0M15216c = m15216c(enumC6981c1Mo15189a3, abstractC7007p0Mo14011d.mo15189a());
                            if (!(abstractC7022xMo15190b2.mo15168i0() instanceof InterfaceC12894b)) {
                                i13 = AbstractC7015t0.f30108a[enumC7019v0M15216c.ordinal()];
                                if (i13 != 1) {
                                    throw new C7017u0("Out-projection in in-position");
                                }
                                if (i13 == 2) {
                                    return new C6989g0(abstractC7022xMo15190b2.mo15168i0().mo15129e().m17094o(), EnumC6981c1.OUT_VARIANCE);
                                }
                            }
                            interfaceC9535aMo15131s0 = abstractC7022xMo15190b2.mo15131s0();
                            if (interfaceC9535aMo15131s0 instanceof InterfaceC6996k) {
                                interfaceC6996k = (InterfaceC6996k) interfaceC9535aMo15131s0;
                            } else {
                                interfaceC6996k = null;
                            }
                            if (interfaceC6996k != null) {
                                interfaceC6996k = null;
                            } else {
                                interfaceC6996k = null;
                            }
                            if (abstractC7007p0Mo14011d.mo15191c()) {
                                return abstractC7007p0Mo14011d;
                            }
                            if (interfaceC6996k != null) {
                                abstractC7022xM15233h = interfaceC6996k.mo15203m(abstractC7007p0Mo14011d.mo15190b());
                            } else {
                                abstractC7022xM15233h = AbstractC7027z0.m15233h(abstractC7007p0Mo14011d.mo15190b(), abstractC7022xMo15190b2.mo15124k0());
                            }
                            if (!abstractC7022xMo15190b2.getAnnotations().isEmpty()) {
                                interfaceC9542hMo15210c = abstractC7013s0.mo15210c(abstractC7022xMo15190b2.getAnnotations());
                                if (interfaceC9542hMo15210c != null) {
                                    m15214a(33);
                                    throw null;
                                }
                                if (interfaceC9542hMo15210c.mo13018n(AbstractC8046p.f34086y)) {
                                    interfaceC9542hMo15210c = new C9546l(interfaceC9542hMo15210c, new C7018v(1));
                                }
                                abstractC7022xM15233h = AbstractC11732g6.m21031i(abstractC7022xM15233h, new C9543i(new InterfaceC9542h[]{abstractC7022xM15233h.getAnnotations(), interfaceC9542hMo15210c}));
                            }
                            if (enumC7019v0M15216c == EnumC7019v0.NO_CONFLICT) {
                                enumC6981c1Mo15189a3 = m15215b(enumC6981c1Mo15189a3, abstractC7007p0Mo14011d.mo15189a());
                            }
                            return new C6989g0(abstractC7022xM15233h, enumC6981c1Mo15189a3);
                        }
                        abstractC7022xMo15190b = abstractC7007p0.mo15190b();
                        enumC6981c1Mo15189a = abstractC7007p0.mo15189a();
                        if (!(abstractC7022xMo15190b.mo15168i0().mo13435f() instanceof InterfaceC9224s0)) {
                            abstractC6978b1Mo15131s0 = abstractC7022xMo15190b.mo15131s0();
                            if (abstractC6978b1Mo15131s0 instanceof C6973a) {
                                c6973a = (C6973a) abstractC6978b1Mo15131s0;
                            } else {
                                c6973a = null;
                            }
                            if (c6973a != null) {
                                abstractC6977b0 = c6973a.f30048c;
                            } else {
                                abstractC6977b0 = null;
                            }
                            if (abstractC6977b0 != null) {
                                if (abstractC7013s0 instanceof C7016u) {
                                    c7016u = (C7016u) abstractC7013s0;
                                    if (c7016u.f30111d) {
                                        c7021w0 = new C7021w0(new C7016u(c7016u.f30109b, c7016u.f30110c, false));
                                    } else {
                                        c7021w0 = this;
                                    }
                                } else {
                                    c7021w0 = this;
                                }
                                abstractC7022xM15222i = c7021w0.m15222i(abstractC6977b0, EnumC6981c1.INVARIANT);
                            }
                            parameters = abstractC7022xMo15190b.mo15168i0().getParameters();
                            newArguments = abstractC7022xMo15190b.mo15166R();
                            arrayList = new ArrayList(parameters.size());
                            z9 = false;
                            for (int i15 = 0; i15 < parameters.size(); i15++) {
                                interfaceC9224s1 = (InterfaceC9224s0) parameters.get(i15);
                                abstractC7007p1 = (AbstractC7007p0) newArguments.get(i15);
                                abstractC7007p0M15223j = m15223j(abstractC7007p1, interfaceC9224s1, i11 + 1);
                                i12 = AbstractC7015t0.f30108a[m15216c(interfaceC9224s1.mo18457G(), abstractC7007p0M15223j.mo15189a()).ordinal()];
                                if (i12 != 1) {
                                    abstractC7007p0M15223j = AbstractC7027z0.m15235j(interfaceC9224s1);
                                } else {
                                    abstractC7007p0M15223j = AbstractC7027z0.m15235j(interfaceC9224s1);
                                }
                                if (abstractC7007p0M15223j != abstractC7007p1) {
                                    z9 = true;
                                }
                                arrayList.add(abstractC7007p0M15223j);
                            }
                            if (z9) {
                                newArguments = arrayList;
                            }
                            InterfaceC9542h newAnnotations = abstractC7013s0.mo15210c(abstractC7022xMo15190b.getAnnotations());
                            AbstractC6405j.m14278f(newArguments, "newArguments");
                            AbstractC6405j.m14278f(newAnnotations, "newAnnotations");
                            abstractC7022xM15155q = AbstractC6979c.m15155q(abstractC7022xMo15190b, newArguments, newAnnotations, 4);
                            if (abstractC7022xM15155q instanceof AbstractC6977b0) {
                                abstractC7022xM15155q = AbstractC6979c.m15137G((AbstractC6977b0) abstractC7022xM15155q, (AbstractC6977b0) abstractC7022xM15222i);
                            }
                            return new C6989g0(abstractC7022xM15155q, enumC6981c1Mo15189a);
                        }
                    }
                } else if (!AbstractC8039i.m17070E(abstractC7022xMo15190b2) && !AbstractC6979c.m15149k(abstractC7022xMo15190b2)) {
                    if (abstractC7007p0Mo14011d != null) {
                        enumC7019v0M15216c = m15216c(enumC6981c1Mo15189a3, abstractC7007p0Mo14011d.mo15189a());
                        if (!(abstractC7022xMo15190b2.mo15168i0() instanceof InterfaceC12894b)) {
                            i13 = AbstractC7015t0.f30108a[enumC7019v0M15216c.ordinal()];
                            if (i13 != 1) {
                                throw new C7017u0("Out-projection in in-position");
                            }
                            if (i13 == 2) {
                                return new C6989g0(abstractC7022xMo15190b2.mo15168i0().mo15129e().m17094o(), EnumC6981c1.OUT_VARIANCE);
                            }
                        }
                        interfaceC9535aMo15131s0 = abstractC7022xMo15190b2.mo15131s0();
                        if (interfaceC9535aMo15131s0 instanceof InterfaceC6996k) {
                            interfaceC6996k = (InterfaceC6996k) interfaceC9535aMo15131s0;
                        } else {
                            interfaceC6996k = null;
                        }
                        if (interfaceC6996k != null || !interfaceC6996k.mo15202I()) {
                            interfaceC6996k = null;
                        }
                        if (abstractC7007p0Mo14011d.mo15191c()) {
                            return abstractC7007p0Mo14011d;
                        }
                        if (interfaceC6996k != null) {
                            abstractC7022xM15233h = interfaceC6996k.mo15203m(abstractC7007p0Mo14011d.mo15190b());
                        } else {
                            abstractC7022xM15233h = AbstractC7027z0.m15233h(abstractC7007p0Mo14011d.mo15190b(), abstractC7022xMo15190b2.mo15124k0());
                        }
                        if (!abstractC7022xMo15190b2.getAnnotations().isEmpty()) {
                            interfaceC9542hMo15210c = abstractC7013s0.mo15210c(abstractC7022xMo15190b2.getAnnotations());
                            if (interfaceC9542hMo15210c != null) {
                                m15214a(33);
                                throw null;
                            }
                            if (interfaceC9542hMo15210c.mo13018n(AbstractC8046p.f34086y)) {
                                interfaceC9542hMo15210c = new C9546l(interfaceC9542hMo15210c, new C7018v(1));
                            }
                            abstractC7022xM15233h = AbstractC11732g6.m21031i(abstractC7022xM15233h, new C9543i(new InterfaceC9542h[]{abstractC7022xM15233h.getAnnotations(), interfaceC9542hMo15210c}));
                        }
                        if (enumC7019v0M15216c == EnumC7019v0.NO_CONFLICT) {
                            enumC6981c1Mo15189a3 = m15215b(enumC6981c1Mo15189a3, abstractC7007p0Mo14011d.mo15189a());
                        }
                        return new C6989g0(abstractC7022xM15233h, enumC6981c1Mo15189a3);
                    }
                    abstractC7022xMo15190b = abstractC7007p0.mo15190b();
                    enumC6981c1Mo15189a = abstractC7007p0.mo15189a();
                    if (!(abstractC7022xMo15190b.mo15168i0().mo13435f() instanceof InterfaceC9224s0)) {
                        abstractC6978b1Mo15131s0 = abstractC7022xMo15190b.mo15131s0();
                        if (abstractC6978b1Mo15131s0 instanceof C6973a) {
                            c6973a = (C6973a) abstractC6978b1Mo15131s0;
                        } else {
                            c6973a = null;
                        }
                        if (c6973a != null) {
                            abstractC6977b0 = c6973a.f30048c;
                        } else {
                            abstractC6977b0 = null;
                        }
                        if (abstractC6977b0 != null) {
                            if (abstractC7013s0 instanceof C7016u) {
                                c7016u = (C7016u) abstractC7013s0;
                                if (c7016u.f30111d) {
                                    c7021w0 = this;
                                } else {
                                    c7021w0 = new C7021w0(new C7016u(c7016u.f30109b, c7016u.f30110c, false));
                                }
                            } else {
                                c7021w0 = this;
                            }
                            abstractC7022xM15222i = c7021w0.m15222i(abstractC6977b0, EnumC6981c1.INVARIANT);
                        }
                        parameters = abstractC7022xMo15190b.mo15168i0().getParameters();
                        newArguments = abstractC7022xMo15190b.mo15166R();
                        arrayList = new ArrayList(parameters.size());
                        z9 = false;
                        while (i15 < parameters.size()) {
                            interfaceC9224s1 = (InterfaceC9224s0) parameters.get(i15);
                            abstractC7007p1 = (AbstractC7007p0) newArguments.get(i15);
                            abstractC7007p0M15223j = m15223j(abstractC7007p1, interfaceC9224s1, i11 + 1);
                            i12 = AbstractC7015t0.f30108a[m15216c(interfaceC9224s1.mo18457G(), abstractC7007p0M15223j.mo15189a()).ordinal()];
                            if (i12 != 1 || i12 == 2) {
                                abstractC7007p0M15223j = AbstractC7027z0.m15235j(interfaceC9224s1);
                            } else if (i12 == 3) {
                                EnumC6981c1 enumC6981c1Mo18457G = interfaceC9224s1.mo18457G();
                                EnumC6981c1 enumC6981c1 = EnumC6981c1.INVARIANT;
                                if (enumC6981c1Mo18457G != enumC6981c1 && !abstractC7007p0M15223j.mo15191c()) {
                                    abstractC7007p0M15223j = new C6989g0(abstractC7007p0M15223j.mo15190b(), enumC6981c1);
                                }
                            }
                            if (abstractC7007p0M15223j != abstractC7007p1) {
                                z9 = true;
                            }
                            arrayList.add(abstractC7007p0M15223j);
                        }
                        if (z9) {
                            newArguments = arrayList;
                        }
                        InterfaceC9542h newAnnotations2 = abstractC7013s0.mo15210c(abstractC7022xMo15190b.getAnnotations());
                        AbstractC6405j.m14278f(newArguments, "newArguments");
                        AbstractC6405j.m14278f(newAnnotations2, "newAnnotations");
                        abstractC7022xM15155q = AbstractC6979c.m15155q(abstractC7022xMo15190b, newArguments, newAnnotations2, 4);
                        if ((abstractC7022xM15155q instanceof AbstractC6977b0) && (abstractC7022xM15222i instanceof AbstractC6977b0)) {
                            abstractC7022xM15155q = AbstractC6979c.m15137G((AbstractC6977b0) abstractC7022xM15155q, (AbstractC6977b0) abstractC7022xM15222i);
                        }
                        return new C6989g0(abstractC7022xM15155q, enumC6981c1Mo15189a);
                    }
                }
            }
        }
        return abstractC7007p0;
    }
}
