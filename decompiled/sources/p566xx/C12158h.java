package p566xx;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: xx.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C12158h {

    /* JADX INFO: renamed from: d */
    public static final C12158h f46107d;

    /* JADX INFO: renamed from: a */
    public final boolean f46108a;

    /* JADX INFO: renamed from: b */
    public final C12156f f46109b;

    /* JADX INFO: renamed from: c */
    public final C12157g f46110c;

    static {
        C12156f c12156f = C12156f.f46104a;
        C12157g c12157g = C12157g.f46105b;
        f46107d = new C12158h(false, c12156f, c12157g);
        new C12158h(true, c12156f, c12157g);
    }

    public C12158h(boolean z9, C12156f bytes, C12157g number) {
        AbstractC6405j.m14278f(bytes, "bytes");
        AbstractC6405j.m14278f(number, "number");
        this.f46108a = z9;
        this.f46109b = bytes;
        this.f46110c = number;
    }

    public final String toString() {
        StringBuilder sbM170v = AbstractC0073a.m170v("HexFormat(\n    upperCase = ");
        sbM170v.append(this.f46108a);
        sbM170v.append(",\n    bytes = BytesHexFormat(\n");
        this.f46109b.m21633a(sbM170v, "        ");
        sbM170v.append('\n');
        sbM170v.append("    ),");
        sbM170v.append('\n');
        sbM170v.append("    number = NumberHexFormat(");
        sbM170v.append('\n');
        this.f46110c.m21634a(sbM170v, "        ");
        sbM170v.append('\n');
        sbM170v.append("    )");
        sbM170v.append('\n');
        sbM170v.append(")");
        return sbM170v.toString();
    }
}
