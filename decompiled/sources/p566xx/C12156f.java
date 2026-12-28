package p566xx;

import com.google.protobuf.EnumC1814f0;
import p004a3.AbstractC0073a;
import p578y9.AbstractC12542nd;

/* JADX INFO: renamed from: xx.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C12156f {

    /* JADX INFO: renamed from: a */
    public static final C12156f f46104a;

    static {
        C12156f c12156f = new C12156f();
        if (!AbstractC12542nd.m22065a("  ") && !AbstractC12542nd.m22065a("") && !AbstractC12542nd.m22065a("")) {
            AbstractC12542nd.m22065a("");
        }
        f46104a = c12156f;
    }

    /* JADX INFO: renamed from: a */
    public final void m21633a(StringBuilder sb2, String str) {
        sb2.append(str);
        sb2.append("bytesPerLine = ");
        sb2.append(EnumC1814f0.EDITION_MAX_VALUE);
        sb2.append(",");
        sb2.append('\n');
        sb2.append(str);
        sb2.append("bytesPerGroup = ");
        sb2.append(EnumC1814f0.EDITION_MAX_VALUE);
        sb2.append(",");
        sb2.append('\n');
        sb2.append(str);
        sb2.append("groupSeparator = \"");
        sb2.append("  ");
        sb2.append("\",");
        sb2.append('\n');
        sb2.append(str);
        sb2.append("byteSeparator = \"");
        sb2.append("");
        sb2.append("\",");
        sb2.append('\n');
        AbstractC0073a.m146B(sb2, str, "bytePrefix = \"", "", "\",");
        sb2.append('\n');
        sb2.append(str);
        sb2.append("byteSuffix = \"");
        sb2.append("");
        sb2.append("\"");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("BytesHexFormat(\n");
        m21633a(sb2, "    ");
        sb2.append('\n');
        sb2.append(")");
        return sb2.toString();
    }
}
