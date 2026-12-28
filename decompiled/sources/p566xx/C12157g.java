package p566xx;

import p004a3.AbstractC0073a;
import p578y9.AbstractC12542nd;

/* JADX INFO: renamed from: xx.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C12157g {

    /* JADX INFO: renamed from: b */
    public static final C12157g f46105b = new C12157g();

    /* JADX INFO: renamed from: a */
    public final boolean f46106a = true;

    public C12157g() {
        if (AbstractC12542nd.m22065a("")) {
            return;
        }
        AbstractC12542nd.m22065a("");
    }

    /* JADX INFO: renamed from: a */
    public final void m21634a(StringBuilder sb2, String str) {
        AbstractC0073a.m146B(sb2, str, "prefix = \"", "", "\",");
        sb2.append('\n');
        sb2.append(str);
        sb2.append("suffix = \"");
        sb2.append("");
        sb2.append("\",");
        sb2.append('\n');
        sb2.append(str);
        sb2.append("removeLeadingZeros = ");
        sb2.append(false);
        sb2.append(',');
        sb2.append('\n');
        sb2.append(str);
        sb2.append("minLength = ");
        sb2.append(1);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("NumberHexFormat(\n");
        m21634a(sb2, "    ");
        sb2.append('\n');
        sb2.append(")");
        return sb2.toString();
    }
}
