package nc;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.ocr.MOCRLang;
import java.util.Arrays;
import p257k3.AbstractC6317a;
import p373pc.C8217b;
import p373pc.C8218c;
import p373pc.InterfaceC8220e;
import p392qc.AbstractC8564e;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: nc.n */
/* JADX INFO: loaded from: classes.dex */
public final class C7534n {

    /* JADX INFO: renamed from: a */
    public final int f31440a;

    /* JADX INFO: renamed from: b */
    public final C8218c f31441b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8220e f31442c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8220e f31443d;

    /* JADX INFO: renamed from: e */
    public final int f31444e;

    /* JADX INFO: renamed from: f */
    public final boolean f31445f;

    /* JADX INFO: renamed from: g */
    public final String f31446g;

    /* JADX WARN: Multi-variable type inference failed */
    public C7534n(int i11, C8218c c8218c, InterfaceC8220e interfaceC8220e, InterfaceC8220e interfaceC8220e2, int i12, boolean z9, String str) {
        if (c8218c == null) {
            throw new NullPointerException("result == null");
        }
        if (interfaceC8220e == null) {
            throw new NullPointerException("sources == null");
        }
        if (interfaceC8220e2 == 0) {
            throw new NullPointerException("exceptions == null");
        }
        if (i12 < 1 || i12 > 6) {
            throw new IllegalArgumentException("bogus branchingness");
        }
        if (((AbstractC8564e) interfaceC8220e2).f36185b.length != 0 && i12 != 6) {
            throw new IllegalArgumentException("exceptions / branchingness mismatch");
        }
        this.f31440a = i11;
        this.f31441b = c8218c;
        this.f31442c = interfaceC8220e;
        this.f31443d = interfaceC8220e2;
        this.f31444e = i12;
        this.f31445f = z9;
        this.f31446g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7534n)) {
            return false;
        }
        C7534n c7534n = (C7534n) obj;
        return this.f31440a == c7534n.f31440a && this.f31444e == c7534n.f31444e && this.f31441b == c7534n.f31441b && this.f31442c.equals(c7534n.f31442c) && this.f31443d.equals(c7534n.f31443d);
    }

    public final int hashCode() {
        return Arrays.hashCode(((AbstractC8564e) this.f31443d).f36185b) + ((Arrays.hashCode(((AbstractC8564e) this.f31442c).f36185b) + AbstractC6317a.m14159c(((this.f31440a * 31) + this.f31444e) * 31, 31, this.f31441b.f34720a)) * 31);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final String toString() {
        String strConcat;
        StringBuffer stringBuffer = new StringBuffer(40);
        stringBuffer.append("Rop{");
        int i11 = this.f31440a;
        switch (i11) {
            case 1:
                strConcat = "nop";
                break;
            case 2:
                strConcat = "move";
                break;
            case 3:
                strConcat = "move-param";
                break;
            case 4:
                strConcat = "move-exception";
                break;
            case 5:
                strConcat = "const";
                break;
            case 6:
                strConcat = "goto";
                break;
            case 7:
                strConcat = "if-eq";
                break;
            case 8:
                strConcat = "if-ne";
                break;
            case 9:
                strConcat = "if-lt";
                break;
            case 10:
                strConcat = "if-ge";
                break;
            case 11:
                strConcat = "if-le";
                break;
            case 12:
                strConcat = "if-gt";
                break;
            case 13:
                strConcat = "switch";
                break;
            case 14:
                strConcat = "add";
                break;
            case 15:
                strConcat = "sub";
                break;
            case 16:
                strConcat = "mul";
                break;
            case 17:
                strConcat = "div";
                break;
            case 18:
                strConcat = "rem";
                break;
            case 19:
                strConcat = "neg";
                break;
            case 20:
                strConcat = "and";
                break;
            case 21:
                strConcat = "or";
                break;
            case 22:
                strConcat = "xor";
                break;
            case 23:
                strConcat = "shl";
                break;
            case 24:
                strConcat = "shr";
                break;
            case 25:
                strConcat = "ushr";
                break;
            case 26:
                strConcat = "not";
                break;
            case 27:
                strConcat = "cmpl";
                break;
            case 28:
                strConcat = "cmpg";
                break;
            case 29:
                strConcat = "conv";
                break;
            case 30:
                strConcat = "to-byte";
                break;
            case 31:
                strConcat = "to-char";
                break;
            case 32:
                strConcat = "to-short";
                break;
            case 33:
                strConcat = "return";
                break;
            case 34:
                strConcat = "array-length";
                break;
            case 35:
                strConcat = "throw";
                break;
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
                strConcat = "monitor-enter";
                break;
            case 37:
                strConcat = "monitor-exit";
                break;
            case 38:
                strConcat = "aget";
                break;
            case 39:
                strConcat = "aput";
                break;
            case MOCRLang.KOREAN /* 40 */:
                strConcat = "new-instance";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                strConcat = "new-array";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                strConcat = "filled-new-array";
                break;
            case 43:
                strConcat = "check-cast";
                break;
            case 44:
                strConcat = "instance-of";
                break;
            case 45:
                strConcat = "get-field";
                break;
            case 46:
                strConcat = "get-static";
                break;
            case 47:
                strConcat = "put-field";
                break;
            case 48:
                strConcat = "put-static";
                break;
            case 49:
                strConcat = "invoke-static";
                break;
            case MOCRLang.CYRILLIC /* 50 */:
                strConcat = "invoke-virtual";
                break;
            case 51:
                strConcat = "invoke-super";
                break;
            case 52:
                strConcat = "invoke-direct";
                break;
            case MOCRLang.RUSSIAN /* 53 */:
                strConcat = "invoke-interface";
                break;
            case MOCRLang.SERBIAN /* 54 */:
            default:
                strConcat = "unknown-".concat(AbstractC11828o6.m21128a(i11));
                break;
            case MOCRLang.UKRAINIAN /* 55 */:
                strConcat = "move-result";
                break;
            case 56:
                strConcat = "move-result-pseudo";
                break;
            case 57:
                strConcat = "fill-array-data";
                break;
        }
        stringBuffer.append(strConcat);
        C8218c c8218c = C8218c.f34695V1;
        C8218c c8218c2 = this.f31441b;
        if (c8218c2 != c8218c) {
            stringBuffer.append(" ");
            stringBuffer.append(c8218c2);
        } else {
            stringBuffer.append(" .");
        }
        stringBuffer.append(" <-");
        InterfaceC8220e interfaceC8220e = this.f31442c;
        int length = ((AbstractC8564e) interfaceC8220e).f36185b.length;
        if (length == 0) {
            stringBuffer.append(" .");
        } else {
            for (int i12 = 0; i12 < length; i12++) {
                stringBuffer.append(' ');
                stringBuffer.append(interfaceC8220e.getType(i12));
            }
        }
        if (this.f31445f) {
            stringBuffer.append(" call");
        }
        InterfaceC8220e interfaceC8220e2 = this.f31443d;
        int length2 = ((AbstractC8564e) interfaceC8220e2).f36185b.length;
        if (length2 != 0) {
            stringBuffer.append(" throws");
            for (int i13 = 0; i13 < length2; i13++) {
                stringBuffer.append(' ');
                if (interfaceC8220e2.getType(i13) == C8218c.f34705m2) {
                    stringBuffer.append("<any>");
                } else {
                    stringBuffer.append(interfaceC8220e2.getType(i13));
                }
            }
        } else {
            int i14 = this.f31444e;
            if (i14 == 1) {
                stringBuffer.append(" flows");
            } else if (i14 == 2) {
                stringBuffer.append(" returns");
            } else if (i14 == 3) {
                stringBuffer.append(" gotos");
            } else if (i14 == 4) {
                stringBuffer.append(" ifs");
            } else if (i14 != 5) {
                stringBuffer.append(" ".concat(AbstractC11828o6.m21128a(i14)));
            } else {
                stringBuffer.append(" switches");
            }
        }
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    public C7534n(int i11, C8218c c8218c, InterfaceC8220e interfaceC8220e, int i12, String str) {
        this(i11, c8218c, interfaceC8220e, C8217b.f34662c, i12, false, str);
    }

    public C7534n(int i11, C8218c c8218c, InterfaceC8220e interfaceC8220e, String str) {
        this(i11, c8218c, interfaceC8220e, C8217b.f34662c, 1, false, str);
    }

    public C7534n(int i11, C8218c c8218c, InterfaceC8220e interfaceC8220e, InterfaceC8220e interfaceC8220e2, String str) {
        this(i11, c8218c, interfaceC8220e, interfaceC8220e2, 6, false, str);
    }

    public C7534n(int i11, C8217b c8217b, InterfaceC8220e interfaceC8220e) {
        this(i11, C8218c.f34695V1, c8217b, interfaceC8220e, 6, true, null);
    }
}
