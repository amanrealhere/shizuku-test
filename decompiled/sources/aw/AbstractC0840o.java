package aw;

import a50.AbstractC0117d;
import bw.C1211a;
import bw.C1212b;
import bw.C1215e;
import bw.C1216f;
import bw.C1218h;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6407l;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p004a3.C0076d;
import p004a3.C0080h;
import p474u9.AbstractC10239r;
import p511vw.InterfaceC10840q;
import rw.AbstractC9242d;
import rw.C9240b;
import rw.C9241c;

/* JADX INFO: renamed from: aw.o */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0840o {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ KProperty[] f3834a;

    /* JADX INFO: renamed from: b */
    public static final C0076d f3835b;

    /* JADX INFO: renamed from: c */
    public static final C0080h f3836c;

    static {
        C6407l c6407l = new C6407l(AbstractC0840o.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmClass;)Z", 1);
        C6417v c6417v = AbstractC6416u.f28156a;
        f3834a = new KProperty[]{c6417v.mo14290e(c6407l), AbstractC2834b.m8488e(AbstractC0840o.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmConstructor;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmFunction;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmProperty;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmValueParameter;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmTypeAlias;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "modality", "getModality(Lkotlin/metadata/KmClass;)Lkotlin/metadata/Modality;", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "visibility", "getVisibility(Lkotlin/metadata/KmClass;)Lkotlin/metadata/Visibility;", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "kind", "getKind(Lkotlin/metadata/KmClass;)Lkotlin/metadata/ClassKind;", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isInner", "isInner(Lkotlin/metadata/KmClass;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isData", "isData(Lkotlin/metadata/KmClass;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isExternal", "isExternal(Lkotlin/metadata/KmClass;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isExpect", "isExpect(Lkotlin/metadata/KmClass;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isValue", "isValue(Lkotlin/metadata/KmClass;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isFunInterface", "isFunInterface(Lkotlin/metadata/KmClass;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "hasEnumEntries", "getHasEnumEntries(Lkotlin/metadata/KmClass;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "visibility", "getVisibility(Lkotlin/metadata/KmConstructor;)Lkotlin/metadata/Visibility;", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isSecondary", "isSecondary(Lkotlin/metadata/KmConstructor;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmConstructor;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "kind", "getKind(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/MemberKind;", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "visibility", "getVisibility(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/Visibility;", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "modality", "getModality(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/Modality;", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isOperator", "isOperator(Lkotlin/metadata/KmFunction;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isInfix", "isInfix(Lkotlin/metadata/KmFunction;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isInline", "isInline(Lkotlin/metadata/KmFunction;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isTailrec", "isTailrec(Lkotlin/metadata/KmFunction;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isExternal", "isExternal(Lkotlin/metadata/KmFunction;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmFunction;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isExpect", "isExpect(Lkotlin/metadata/KmFunction;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmFunction;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "visibility", "getVisibility(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/Visibility;", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "modality", "getModality(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/Modality;", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "kind", "getKind(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/MemberKind;", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isVar", "isVar(Lkotlin/metadata/KmProperty;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isConst", "isConst(Lkotlin/metadata/KmProperty;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isLateinit", "isLateinit(Lkotlin/metadata/KmProperty;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "hasConstant", "getHasConstant(Lkotlin/metadata/KmProperty;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isExternal", "isExternal(Lkotlin/metadata/KmProperty;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isDelegated", "isDelegated(Lkotlin/metadata/KmProperty;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isExpect", "isExpect(Lkotlin/metadata/KmProperty;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "visibility", "getVisibility(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/metadata/Visibility;", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "modality", "getModality(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/metadata/Modality;", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isNotDefault", "isNotDefault(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isExternal", "isExternal(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isInline", "isInline(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isNullable", "isNullable(Lkotlin/metadata/KmType;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmType;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isDefinitelyNonNull", "isDefinitelyNonNull(Lkotlin/metadata/KmType;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isReified", "isReified(Lkotlin/metadata/KmTypeParameter;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "visibility", "getVisibility(Lkotlin/metadata/KmTypeAlias;)Lkotlin/metadata/Visibility;", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "declaresDefaultValue", "getDeclaresDefaultValue(Lkotlin/metadata/KmValueParameter;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isCrossinline", "isCrossinline(Lkotlin/metadata/KmValueParameter;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isNoinline", "isNoinline(Lkotlin/metadata/KmValueParameter;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isNegated", "isNegated(Lkotlin/metadata/KmEffectExpression;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC0840o.class, "isNullCheckPredicate", "isNullCheckPredicate(Lkotlin/metadata/KmEffectExpression;)Z", 1, c6417v)};
        C9240b HAS_ANNOTATIONS = AbstractC9242d.f38136c;
        AbstractC6405j.m14277e(HAS_ANNOTATIONS, "HAS_ANNOTATIONS");
        C1218h c1218h = new C1218h(HAS_ANNOTATIONS);
        C1211a c1211a = C1211a.f5107b;
        if (c1218h.f5115b != 1 || c1218h.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h, " was passed").toString());
        }
        C1218h c1218h2 = new C1218h(HAS_ANNOTATIONS);
        int i11 = C1212b.f5108b;
        if (c1218h2.f5115b != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h2, " was passed").toString());
        }
        AbstractC10239r.m19509a(new C1218h(HAS_ANNOTATIONS));
        C1218h c1218h3 = new C1218h(HAS_ANNOTATIONS);
        C1215e c1215e = C1215e.f5111b;
        if (c1218h3.f5115b != 1 || c1218h3.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h3, " was passed").toString());
        }
        AbstractC10239r.m19512d(new C1218h(HAS_ANNOTATIONS));
        AbstractC10239r.m19513e(new C1218h(HAS_ANNOTATIONS));
        C1218h c1218h4 = new C1218h(HAS_ANNOTATIONS);
        int i12 = AbstractC0802a.f3778e;
        if (c1218h4.f5115b != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h4, " was passed").toString());
        }
        AbstractC10239r.m19511c(C0820g.f3803b);
        AbstractC10239r.m19514f(C0836m.f3815b);
        C0808c c0808c = C0808c.f3790b;
        C9241c CLASS_KIND = AbstractC9242d.f38139f;
        AbstractC6405j.m14277e(CLASS_KIND, "CLASS_KIND");
        EnumEntries enumEntriesM2324a = EnumC0842p.m2324a();
        EnumEntries enumEntriesM2324a2 = EnumC0842p.m2324a();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(enumEntriesM2324a2, 10));
        Iterator<E> it = enumEntriesM2324a2.iterator();
        while (it.hasNext()) {
            arrayList.add(((EnumC0842p) it.next()).m2325b());
        }
        f3835b = new C0076d(c0808c, CLASS_KIND, enumEntriesM2324a, arrayList);
        C9240b IS_INNER = AbstractC9242d.f38140g;
        AbstractC6405j.m14277e(IS_INNER, "IS_INNER");
        C1218h c1218h5 = new C1218h(IS_INNER);
        C1211a c1211a2 = C1211a.f5107b;
        if (c1218h5.f5115b != 1 || c1218h5.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h5, " was passed").toString());
        }
        C9240b IS_DATA = AbstractC9242d.f38141h;
        AbstractC6405j.m14277e(IS_DATA, "IS_DATA");
        C1218h c1218h6 = new C1218h(IS_DATA);
        if (c1218h6.f5115b != 1 || c1218h6.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h6, " was passed").toString());
        }
        C9240b IS_EXTERNAL_CLASS = AbstractC9242d.f38142i;
        AbstractC6405j.m14277e(IS_EXTERNAL_CLASS, "IS_EXTERNAL_CLASS");
        C1218h c1218h7 = new C1218h(IS_EXTERNAL_CLASS);
        if (c1218h7.f5115b != 1 || c1218h7.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h7, " was passed").toString());
        }
        C9240b IS_EXPECT_CLASS = AbstractC9242d.f38143j;
        AbstractC6405j.m14277e(IS_EXPECT_CLASS, "IS_EXPECT_CLASS");
        C1218h c1218h8 = new C1218h(IS_EXPECT_CLASS);
        if (c1218h8.f5115b != 1 || c1218h8.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h8, " was passed").toString());
        }
        C9240b IS_VALUE_CLASS = AbstractC9242d.f38144k;
        AbstractC6405j.m14277e(IS_VALUE_CLASS, "IS_VALUE_CLASS");
        f3836c = new C0080h(c1211a2, new C1218h(IS_VALUE_CLASS));
        C9240b IS_FUN_INTERFACE = AbstractC9242d.f38145l;
        AbstractC6405j.m14277e(IS_FUN_INTERFACE, "IS_FUN_INTERFACE");
        C1218h c1218h9 = new C1218h(IS_FUN_INTERFACE);
        if (c1218h9.f5115b != 1 || c1218h9.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h9, " was passed").toString());
        }
        C9240b HAS_ENUM_ENTRIES = AbstractC9242d.f38146m;
        AbstractC6405j.m14277e(HAS_ENUM_ENTRIES, "HAS_ENUM_ENTRIES");
        C1218h c1218h10 = new C1218h(HAS_ENUM_ENTRIES);
        if (c1218h10.f5115b != 1 || c1218h10.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h10, " was passed").toString());
        }
        AbstractC10239r.m19514f(C0838n.f3816b);
        C9240b IS_SECONDARY = AbstractC9242d.f38147n;
        AbstractC6405j.m14277e(IS_SECONDARY, "IS_SECONDARY");
        C1218h c1218h11 = new C1218h(IS_SECONDARY);
        int i13 = C1212b.f5108b;
        if (c1218h11.f5115b != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h11, " was passed").toString());
        }
        C9240b IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES = AbstractC9242d.f38148o;
        AbstractC6405j.m14277e(IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES, "IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES");
        C1218h c1218h12 = new C1218h(IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES);
        if (c1218h12.f5115b != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h12, " was passed").toString());
        }
        AbstractC10239r.m19510b(C0811d.f3794b);
        AbstractC10239r.m19514f(C0826i.f3807b);
        AbstractC10239r.m19511c(C0823h.f3805b);
        C9240b IS_OPERATOR = AbstractC9242d.f38150q;
        AbstractC6405j.m14277e(IS_OPERATOR, "IS_OPERATOR");
        AbstractC10239r.m19509a(new C1218h(IS_OPERATOR));
        C9240b IS_INFIX = AbstractC9242d.f38151r;
        AbstractC6405j.m14277e(IS_INFIX, "IS_INFIX");
        AbstractC10239r.m19509a(new C1218h(IS_INFIX));
        C9240b IS_INLINE = AbstractC9242d.f38152s;
        AbstractC6405j.m14277e(IS_INLINE, "IS_INLINE");
        AbstractC10239r.m19509a(new C1218h(IS_INLINE));
        C9240b IS_TAILREC = AbstractC9242d.f38153t;
        AbstractC6405j.m14277e(IS_TAILREC, "IS_TAILREC");
        AbstractC10239r.m19509a(new C1218h(IS_TAILREC));
        C9240b IS_EXTERNAL_FUNCTION = AbstractC9242d.f38154u;
        AbstractC6405j.m14277e(IS_EXTERNAL_FUNCTION, "IS_EXTERNAL_FUNCTION");
        AbstractC10239r.m19509a(new C1218h(IS_EXTERNAL_FUNCTION));
        C9240b IS_SUSPEND = AbstractC9242d.f38155v;
        AbstractC6405j.m14277e(IS_SUSPEND, "IS_SUSPEND");
        AbstractC10239r.m19509a(new C1218h(IS_SUSPEND));
        C9240b IS_EXPECT_FUNCTION = AbstractC9242d.f38156w;
        AbstractC6405j.m14277e(IS_EXPECT_FUNCTION, "IS_EXPECT_FUNCTION");
        AbstractC10239r.m19509a(new C1218h(IS_EXPECT_FUNCTION));
        C9240b IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES = AbstractC9242d.f38157x;
        AbstractC6405j.m14277e(IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES, "IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES");
        AbstractC10239r.m19509a(new C1218h(IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES));
        AbstractC10239r.m19514f(C0829j.f3809b);
        AbstractC10239r.m19511c(C0814e.f3797b);
        AbstractC10239r.m19510b(C0805b.f3785b);
        C9240b IS_VAR = AbstractC9242d.f38158y;
        AbstractC6405j.m14277e(IS_VAR, "IS_VAR");
        C1218h c1218h13 = new C1218h(IS_VAR);
        C1215e c1215e2 = C1215e.f5111b;
        if (c1218h13.f5115b != 1 || c1218h13.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h13, " was passed").toString());
        }
        C9240b IS_CONST = AbstractC9242d.f38119B;
        AbstractC6405j.m14277e(IS_CONST, "IS_CONST");
        C1218h c1218h14 = new C1218h(IS_CONST);
        if (c1218h14.f5115b != 1 || c1218h14.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h14, " was passed").toString());
        }
        C9240b IS_LATEINIT = AbstractC9242d.f38120C;
        AbstractC6405j.m14277e(IS_LATEINIT, "IS_LATEINIT");
        C1218h c1218h15 = new C1218h(IS_LATEINIT);
        if (c1218h15.f5115b != 1 || c1218h15.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h15, " was passed").toString());
        }
        C9240b HAS_CONSTANT = AbstractC9242d.f38121D;
        AbstractC6405j.m14277e(HAS_CONSTANT, "HAS_CONSTANT");
        C1218h c1218h16 = new C1218h(HAS_CONSTANT);
        if (c1218h16.f5115b != 1 || c1218h16.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h16, " was passed").toString());
        }
        C9240b IS_EXTERNAL_PROPERTY = AbstractC9242d.f38122E;
        AbstractC6405j.m14277e(IS_EXTERNAL_PROPERTY, "IS_EXTERNAL_PROPERTY");
        C1218h c1218h17 = new C1218h(IS_EXTERNAL_PROPERTY);
        if (c1218h17.f5115b != 1 || c1218h17.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h17, " was passed").toString());
        }
        C9240b IS_DELEGATED = AbstractC9242d.f38123F;
        AbstractC6405j.m14277e(IS_DELEGATED, "IS_DELEGATED");
        C1218h c1218h18 = new C1218h(IS_DELEGATED);
        if (c1218h18.f5115b != 1 || c1218h18.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h18, " was passed").toString());
        }
        C9240b IS_EXPECT_PROPERTY = AbstractC9242d.f38124G;
        AbstractC6405j.m14277e(IS_EXPECT_PROPERTY, "IS_EXPECT_PROPERTY");
        C1218h c1218h19 = new C1218h(IS_EXPECT_PROPERTY);
        if (c1218h19.f5115b != 1 || c1218h19.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h19, " was passed").toString());
        }
        AbstractC10239r.m19514f(C0832k.f3811b);
        AbstractC10239r.m19511c(C0817f.f3801b);
        C9240b IS_NOT_DEFAULT = AbstractC9242d.f38128K;
        AbstractC6405j.m14277e(IS_NOT_DEFAULT, "IS_NOT_DEFAULT");
        AbstractC10239r.m19512d(new C1218h(IS_NOT_DEFAULT));
        C9240b IS_EXTERNAL_ACCESSOR = AbstractC9242d.f38129L;
        AbstractC6405j.m14277e(IS_EXTERNAL_ACCESSOR, "IS_EXTERNAL_ACCESSOR");
        AbstractC10239r.m19512d(new C1218h(IS_EXTERNAL_ACCESSOR));
        C9240b IS_INLINE_ACCESSOR = AbstractC9242d.f38130M;
        AbstractC6405j.m14277e(IS_INLINE_ACCESSOR, "IS_INLINE_ACCESSOR");
        AbstractC10239r.m19512d(new C1218h(IS_INLINE_ACCESSOR));
        int i14 = C1216f.f5112b;
        C9240b c9240b = AbstractC9242d.f38134a;
        int i15 = c9240b.f303a + 1;
        int i16 = c9240b.f304b;
        C1218h c1218h20 = new C1218h(i15, i16, 1);
        if (i16 != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h20, " was passed").toString());
        }
        C9240b c9240b2 = AbstractC9242d.f38135b;
        int i17 = c9240b2.f303a + 1;
        int i18 = c9240b2.f304b;
        C1218h c1218h21 = new C1218h(i17, i18, 1);
        if (i18 != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h21, " was passed").toString());
        }
        int i19 = AbstractC0802a.f3778e;
        AbstractC10239r.m19514f(C0834l.f3813b);
        C9240b DECLARES_DEFAULT_VALUE = AbstractC9242d.f38125H;
        AbstractC6405j.m14277e(DECLARES_DEFAULT_VALUE, "DECLARES_DEFAULT_VALUE");
        AbstractC10239r.m19513e(new C1218h(DECLARES_DEFAULT_VALUE));
        C9240b IS_CROSSINLINE = AbstractC9242d.f38126I;
        AbstractC6405j.m14277e(IS_CROSSINLINE, "IS_CROSSINLINE");
        AbstractC10239r.m19513e(new C1218h(IS_CROSSINLINE));
        C9240b IS_NOINLINE = AbstractC9242d.f38127J;
        AbstractC6405j.m14277e(IS_NOINLINE, "IS_NOINLINE");
        AbstractC10239r.m19513e(new C1218h(IS_NOINLINE));
        int i21 = AbstractC0802a.f3778e;
        C9240b IS_NEGATED = AbstractC9242d.f38131N;
        AbstractC6405j.m14277e(IS_NEGATED, "IS_NEGATED");
        C1218h c1218h22 = new C1218h(IS_NEGATED);
        if (c1218h22.f5115b != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h22, " was passed").toString());
        }
        int i22 = AbstractC0802a.f3778e;
        C9240b IS_NULL_CHECK_PREDICATE = AbstractC9242d.f38132O;
        AbstractC6405j.m14277e(IS_NULL_CHECK_PREDICATE, "IS_NULL_CHECK_PREDICATE");
        C1218h c1218h23 = new C1218h(IS_NULL_CHECK_PREDICATE);
        if (c1218h23.f5115b != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h23, " was passed").toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static final EnumC0842p m2323a(C0839n0 c0839n0) {
        KProperty property = f3834a[9];
        C0076d c0076d = f3835b;
        c0076d.getClass();
        AbstractC6405j.m14278f(property, "property");
        return (EnumC0842p) ((Enum) ((EnumEntries) c0076d.f180d).get(((InterfaceC10840q) ((AbstractC0117d) c0076d.f179c).mo337d(((Number) ((C6407l) c0076d.f178b).get(c0839n0)).intValue())).mo17401a()));
    }
}
