package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p566xx.AbstractC12155e;
import p578y9.AbstractC12688vf;
import p623zx.C13215a;
import py.C8352e;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.e2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9292e2 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9292e2 f38276a = new C9292e2();

    /* JADX INFO: renamed from: b */
    public static final C9298g1 f38277b = new C9298g1("kotlin.uuid.Uuid", C8352e.f35392j);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        String strConcat;
        String uuidString = interfaceC8733c.mo17914o();
        AbstractC6405j.m14278f(uuidString, "uuidString");
        int length = uuidString.length();
        if (length == 32) {
            long jM21631b = AbstractC12155e.m21631b(0, 16, uuidString);
            long jM21631b2 = AbstractC12155e.m21631b(16, 32, uuidString);
            if (jM21631b != 0 || jM21631b2 != 0) {
                return new C13215a(jM21631b, jM21631b2);
            }
        } else {
            if (length != 36) {
                StringBuilder sb2 = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                if (uuidString.length() <= 64) {
                    strConcat = uuidString;
                } else {
                    String strSubstring = uuidString.substring(0, 64);
                    AbstractC6405j.m14277e(strSubstring, "substring(...)");
                    strConcat = strSubstring.concat("...");
                }
                sb2.append(strConcat);
                sb2.append("\" of length ");
                sb2.append(uuidString.length());
                throw new IllegalArgumentException(sb2.toString());
            }
            long jM21631b3 = AbstractC12155e.m21631b(0, 8, uuidString);
            AbstractC12688vf.m22205a(8, uuidString);
            long jM21631b4 = AbstractC12155e.m21631b(9, 13, uuidString);
            AbstractC12688vf.m22205a(13, uuidString);
            long jM21631b5 = AbstractC12155e.m21631b(14, 18, uuidString);
            AbstractC12688vf.m22205a(18, uuidString);
            long jM21631b6 = AbstractC12155e.m21631b(19, 23, uuidString);
            AbstractC12688vf.m22205a(23, uuidString);
            long j11 = (jM21631b4 << 16) | (jM21631b3 << 32) | jM21631b5;
            long jM21631b7 = AbstractC12155e.m21631b(24, 36, uuidString) | (jM21631b6 << 48);
            if (j11 != 0 || jM21631b7 != 0) {
                return new C13215a(j11, jM21631b7);
            }
        }
        return C13215a.f48441c;
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38277b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        C13215a value = (C13215a) obj;
        AbstractC6405j.m14278f(value, "value");
        interfaceC8734d.mo17922C(value.toString());
    }
}
