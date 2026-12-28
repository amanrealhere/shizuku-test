package p610zc;

import bd.AbstractC1112h;
import bd.C1114j;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import p193hd.C5412a;
import p193hd.C5415d;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: zc.e0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnumC13098e0 {
    private static final /* synthetic */ EnumC13098e0[] $VALUES;
    public static final EnumC13098e0 BIG_DECIMAL;
    public static final EnumC13098e0 DOUBLE;
    public static final EnumC13098e0 LAZILY_PARSED_NUMBER;
    public static final EnumC13098e0 LONG_OR_DOUBLE;

    static {
        EnumC13098e0 enumC13098e0 = new EnumC13098e0() { // from class: zc.a0
            @Override // p610zc.EnumC13098e0
            /* JADX INFO: renamed from: a */
            public final Number mo22563a(C5412a c5412a) {
                return Double.valueOf(c5412a.mo3501L());
            }
        };
        DOUBLE = enumC13098e0;
        EnumC13098e0 enumC13098e1 = new EnumC13098e0() { // from class: zc.b0
            @Override // p610zc.EnumC13098e0
            /* JADX INFO: renamed from: a */
            public final Number mo22563a(C5412a c5412a) {
                return new C1114j(c5412a.mo3507a0());
            }
        };
        LAZILY_PARSED_NUMBER = enumC13098e1;
        EnumC13098e0 enumC13098e2 = new EnumC13098e0() { // from class: zc.c0
            /* JADX INFO: renamed from: b */
            public static Double m22564b(String str, C5412a c5412a) throws C5415d {
                try {
                    Double dValueOf = Double.valueOf(str);
                    if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                        if (!(c5412a.f25086b == EnumC13122z.LENIENT)) {
                            throw new C5415d("JSON forbids NaN and infinities: " + dValueOf + "; at path " + c5412a.mo3520x());
                        }
                    }
                    return dValueOf;
                } catch (NumberFormatException e2) {
                    StringBuilder sbM8501r = AbstractC2834b.m8501r("Cannot parse ", str, "; at path ");
                    sbM8501r.append(c5412a.mo3520x());
                    throw new C13114r(sbM8501r.toString(), e2);
                }
            }

            @Override // p610zc.EnumC13098e0
            /* JADX INFO: renamed from: a */
            public final Number mo22563a(C5412a c5412a) throws IOException {
                String strMo3507a0 = c5412a.mo3507a0();
                if (strMo3507a0.indexOf(46) >= 0) {
                    return m22564b(strMo3507a0, c5412a);
                }
                try {
                    return Long.valueOf(Long.parseLong(strMo3507a0));
                } catch (NumberFormatException unused) {
                    return m22564b(strMo3507a0, c5412a);
                }
            }
        };
        LONG_OR_DOUBLE = enumC13098e2;
        EnumC13098e0 enumC13098e3 = new EnumC13098e0() { // from class: zc.d0
            @Override // p610zc.EnumC13098e0
            /* JADX INFO: renamed from: a */
            public final Number mo22563a(C5412a c5412a) throws IOException {
                String strMo3507a0 = c5412a.mo3507a0();
                try {
                    return AbstractC1112h.m2784j(strMo3507a0);
                } catch (NumberFormatException e2) {
                    StringBuilder sbM8501r = AbstractC2834b.m8501r("Cannot parse ", strMo3507a0, "; at path ");
                    sbM8501r.append(c5412a.mo3520x());
                    throw new C13114r(sbM8501r.toString(), e2);
                }
            }
        };
        BIG_DECIMAL = enumC13098e3;
        $VALUES = new EnumC13098e0[]{enumC13098e0, enumC13098e1, enumC13098e2, enumC13098e3};
    }

    public static EnumC13098e0 valueOf(String str) {
        return (EnumC13098e0) Enum.valueOf(EnumC13098e0.class, str);
    }

    public static EnumC13098e0[] values() {
        return (EnumC13098e0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public abstract Number mo22563a(C5412a c5412a);
}
