package p389q8;

import android.util.Base64;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Arrays;
import p004a3.AbstractC0073a;
import p306m8.C7238b;
import p319n8.EnumC7515c;

/* JADX INFO: renamed from: q8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8541b {

    /* JADX INFO: renamed from: a */
    public final String f36128a;

    /* JADX INFO: renamed from: b */
    public final byte[] f36129b;

    /* JADX INFO: renamed from: c */
    public final EnumC7515c f36130c;

    public C8541b(String str, byte[] bArr, EnumC7515c enumC7515c) {
        this.f36128a = str;
        this.f36129b = bArr;
        this.f36130c = enumC7515c;
    }

    /* JADX INFO: renamed from: a */
    public static C7238b m17636a() {
        C7238b c7238b = new C7238b(9, false);
        EnumC7515c enumC7515c = EnumC7515c.DEFAULT;
        if (enumC7515c == null) {
            throw new NullPointerException("Null priority");
        }
        c7238b.f30699d = enumC7515c;
        return c7238b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8541b) {
            C8541b c8541b = (C8541b) obj;
            if (this.f36128a.equals(c8541b.f36128a) && Arrays.equals(this.f36129b, c8541b.f36129b) && this.f36130c.equals(c8541b.f36130c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f36130c.hashCode() ^ ((((this.f36128a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f36129b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.f36129b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb2 = new StringBuilder("TransportContext(");
        sb2.append(this.f36128a);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f36130c);
        sb2.append(ArcCommonLog.TAG_COMMA);
        return AbstractC0073a.m167s(sb2, strEncodeToString, ")");
    }
}
