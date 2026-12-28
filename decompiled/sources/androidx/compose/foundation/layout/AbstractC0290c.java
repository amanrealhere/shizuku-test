package androidx.compose.foundation.layout;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.C0056t;
import p135f1.C4508a;
import p135f1.C4509b;
import p135f1.C4511d;
import p135f1.InterfaceC4519l;
import p163g0.EnumC4989w;
import p382q0.AbstractC8399i;
import p437s0.AbstractC9373l;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0290c {

    /* JADX INFO: renamed from: a */
    public static final FillElement f1289a;

    /* JADX INFO: renamed from: b */
    public static final FillElement f1290b;

    /* JADX INFO: renamed from: c */
    public static final WrapContentElement f1291c;

    /* JADX INFO: renamed from: d */
    public static final WrapContentElement f1292d;

    /* JADX INFO: renamed from: e */
    public static final WrapContentElement f1293e;

    /* JADX INFO: renamed from: f */
    public static final WrapContentElement f1294f;

    static {
        EnumC4989w enumC4989w = EnumC4989w.Horizontal;
        f1289a = new FillElement(enumC4989w);
        EnumC4989w enumC4989w2 = EnumC4989w.Both;
        f1290b = new FillElement(enumC4989w2);
        C4509b c4509b = C4508a.f22149Y;
        int i11 = 10;
        f1291c = new WrapContentElement(enumC4989w, new C0056t(i11, c4509b), c4509b);
        C4509b c4509b2 = C4508a.f22148X;
        f1292d = new WrapContentElement(enumC4989w, new C0056t(i11, c4509b2), c4509b2);
        C4511d c4511d = C4508a.f22155e;
        int i12 = 9;
        f1293e = new WrapContentElement(enumC4989w2, new C0056t(i12, c4511d), c4511d);
        C4511d c4511d2 = C4508a.f22151a;
        f1294f = new WrapContentElement(enumC4989w2, new C0056t(i12, c4511d2), c4511d2);
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4519l m753a(InterfaceC4519l interfaceC4519l, float f11, float f12) {
        return interfaceC4519l.mo11932d(new UnspecifiedConstraintsElement(f11, f12));
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4519l m754b(InterfaceC4519l interfaceC4519l, float f11) {
        return interfaceC4519l.mo11932d(new SizeElement(0.0f, f11, 0.0f, f11, 5));
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC4519l m755c(InterfaceC4519l interfaceC4519l, float f11) {
        return interfaceC4519l.mo11932d(new SizeElement(0.0f, Float.NaN, 0.0f, f11, 5));
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4519l m756d(InterfaceC4519l interfaceC4519l) {
        float f11 = AbstractC9373l.f38545c;
        return interfaceC4519l.mo11932d(new SizeElement(f11, f11, f11, f11, false));
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC4519l m757e(InterfaceC4519l interfaceC4519l, float f11, float f12) {
        return interfaceC4519l.mo11932d(new SizeElement(f11, f12, f11, f12, false));
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC4519l m758f(InterfaceC4519l interfaceC4519l, float f11, float f12) {
        return interfaceC4519l.mo11932d(new SizeElement(f11, f12, Float.NaN, Float.NaN, false));
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC4519l m759g(float f11) {
        return new SizeElement(f11, f11, f11, f11, true);
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC4519l m760h(InterfaceC4519l interfaceC4519l, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white));
        return interfaceC4519l.mo11932d(new SizeElement(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat, fIntBitsToFloat2, true));
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceC4519l m761i(InterfaceC4519l interfaceC4519l) {
        return interfaceC4519l.mo11932d(new SizeElement(AbstractC8399i.f35610a, Float.NaN, AbstractC8399i.f35611b, Float.NaN, true));
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC4519l m762j(float f11) {
        return new SizeElement(f11, 0.0f, f11, 0.0f, 10);
    }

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
    /* JADX INFO: renamed from: k */
    public static InterfaceC4519l m763k(InterfaceC4519l interfaceC4519l) {
        WrapContentElement wrapContentElement;
        C4511d c4511d = C4508a.f22155e;
        if (c4511d.equals(c4511d)) {
            wrapContentElement = f1293e;
        } else {
            wrapContentElement = c4511d.equals(C4508a.f22151a) ? f1294f : new WrapContentElement(EnumC4989w.Both, new C0056t(9, c4511d), c4511d);
        }
        return interfaceC4519l.mo11932d(wrapContentElement);
    }

    /* JADX INFO: renamed from: l */
    public static InterfaceC4519l m764l(InterfaceC4519l interfaceC4519l) {
        WrapContentElement wrapContentElement;
        C4509b c4509b = C4508a.f22149Y;
        if (AbstractC6405j.m14274b(c4509b, c4509b)) {
            wrapContentElement = f1291c;
        } else {
            wrapContentElement = AbstractC6405j.m14274b(c4509b, C4508a.f22148X) ? f1292d : new WrapContentElement(EnumC4989w.Horizontal, new C0056t(10, c4509b), c4509b);
        }
        return interfaceC4519l.mo11932d(wrapContentElement);
    }
}
