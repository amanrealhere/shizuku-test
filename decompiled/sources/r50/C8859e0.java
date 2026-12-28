package r50;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.io.EOFException;
import java.lang.reflect.Method;
import java.util.Objects;
import p227iz.C5906g;

/* JADX INFO: renamed from: r50.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8859e0 extends AbstractC8887s0 {

    /* JADX INFO: renamed from: d */
    public final Method f36949d;

    /* JADX INFO: renamed from: e */
    public final int f36950e;

    /* JADX INFO: renamed from: f */
    public final String f36951f;

    /* JADX INFO: renamed from: g */
    public final C8850a f36952g;

    /* JADX INFO: renamed from: h */
    public final boolean f36953h;

    public C8859e0(Method method, int i11, String str, boolean z9) {
        C8850a c8850a = C8850a.f36925b;
        this.f36949d = method;
        this.f36950e = i11;
        Objects.requireNonNull(str, "name == null");
        this.f36951f = str;
        this.f36952g = c8850a;
        this.f36953h = z9;
    }

    @Override // r50.AbstractC8887s0
    /* JADX INFO: renamed from: a */
    public final void mo18134a(C8873l0 c8873l0, Object obj) throws EOFException {
        String strM13513M;
        String str = this.f36951f;
        if (obj == null) {
            throw AbstractC8887s0.m18167n(this.f36949d, this.f36950e, AbstractC2834b.m8493j("Path parameter \"", str, "\" value must not be null."), new Object[0]);
        }
        this.f36952g.getClass();
        String string = obj.toString();
        if (c8873l0.f36971c == null) {
            throw new AssertionError();
        }
        int length = string.length();
        int iCharCount = 0;
        while (true) {
            if (iCharCount >= length) {
                strM13513M = string;
                break;
            }
            int iCodePointAt = string.codePointAt(iCharCount);
            boolean z9 = this.f36953h;
            int i11 = 47;
            int i12 = -1;
            int i13 = 127;
            int i14 = 32;
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z9 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                C5906g c5906g = new C5906g();
                c5906g.m13536j0(0, iCharCount, string);
                C5906g c5906g2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = string.codePointAt(iCharCount);
                    if (!z9 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 < i14 || iCodePointAt2 >= i13 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != i12 || (!z9 && (iCodePointAt2 == i11 || iCodePointAt2 == 37))) {
                            if (c5906g2 == null) {
                                c5906g2 = new C5906g();
                            }
                            c5906g2.m13538l0(iCodePointAt2);
                            long j11 = c5906g2.f26512b;
                            long j12 = 0;
                            while (j12 < j11) {
                                byte bM13507F = c5906g2.m13507F(j12);
                                c5906g.m13524a0(37);
                                char[] cArr = C8873l0.f36967l;
                                c5906g.m13524a0(cArr[((bM13507F & 255) >> 4) & 15]);
                                c5906g.m13524a0(cArr[bM13507F & 15]);
                                j12++;
                                c5906g2 = c5906g2;
                            }
                            c5906g2.m13523a();
                        } else {
                            c5906g.m13538l0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i11 = 47;
                    i12 = -1;
                    i13 = 127;
                    i14 = 32;
                }
                strM13513M = c5906g.m13513M();
                break;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strReplace = c8873l0.f36971c.replace("{" + str + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, strM13513M);
        if (C8873l0.f36968m.matcher(strReplace).matches()) {
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(string));
        }
        c8873l0.f36971c = strReplace;
    }
}
