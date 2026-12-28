package p557xo;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xo.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C12040d {

    /* JADX INFO: renamed from: a */
    public final int f45851a;

    /* JADX INFO: renamed from: b */
    public final String f45852b;

    /* JADX INFO: renamed from: c */
    public final String f45853c;

    /* JADX INFO: renamed from: d */
    public final C12039c f45854d;

    /* JADX INFO: renamed from: e */
    public final Map f45855e;

    public C12040d(int i11, String str, String str2, C12039c c12039c, LinkedHashMap linkedHashMap) {
        this.f45851a = i11;
        this.f45852b = str;
        this.f45853c = str2;
        this.f45854d = c12039c;
        this.f45855e = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12040d)) {
            return false;
        }
        C12040d c12040d = (C12040d) obj;
        return this.f45851a == c12040d.f45851a && AbstractC6405j.m14274b(this.f45852b, c12040d.f45852b) && AbstractC6405j.m14274b(this.f45853c, c12040d.f45853c) && AbstractC6405j.m14274b(this.f45854d, c12040d.f45854d) && AbstractC6405j.m14274b(this.f45855e, c12040d.f45855e);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f45851a) * 31;
        String str = this.f45852b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f45853c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C12039c c12039c = this.f45854d;
        int iHashCode4 = (iHashCode3 + (c12039c == null ? 0 : c12039c.hashCode())) * 31;
        Map map = this.f45855e;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM8499p = AbstractC2834b.m8499p("ToolCall(index=", this.f45851a, ", id=", this.f45852b, ", type=");
        sbM8499p.append(this.f45853c);
        sbM8499p.append(", function=");
        sbM8499p.append(this.f45854d);
        sbM8499p.append(", extraFields=");
        sbM8499p.append(this.f45855e);
        sbM8499p.append(")");
        return sbM8499p.toString();
    }
}
