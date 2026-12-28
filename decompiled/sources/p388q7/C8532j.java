package p388q7;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* JADX INFO: renamed from: q7.j */
/* JADX INFO: loaded from: classes.dex */
public final class C8532j extends AbstractC8526d {

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f36109d;

    /* JADX INFO: renamed from: e */
    public final LinkedList f36110e;

    public C8532j() {
        super(EnumC8531i.MAP);
        this.f36110e = new LinkedList();
        this.f36109d = new LinkedHashMap();
    }

    @Override // p388q7.AbstractC8526d, p388q7.AbstractC8527e
    public final boolean equals(Object obj) {
        if (obj instanceof C8532j) {
            C8532j c8532j = (C8532j) obj;
            if (super.equals(obj) && this.f36109d.equals(c8532j.f36109d)) {
                return true;
            }
        }
        return false;
    }

    @Override // p388q7.AbstractC8526d, p388q7.AbstractC8527e
    public final int hashCode() {
        return this.f36109d.hashCode() ^ super.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f36104c) {
            sb2.append("{_ ");
        } else {
            sb2.append("{ ");
        }
        for (AbstractC8527e abstractC8527e : this.f36110e) {
            sb2.append(abstractC8527e);
            sb2.append(": ");
            sb2.append(this.f36109d.get(abstractC8527e));
            sb2.append(ArcCommonLog.TAG_COMMA);
        }
        if (sb2.toString().endsWith(ArcCommonLog.TAG_COMMA)) {
            sb2.setLength(sb2.length() - 2);
        }
        sb2.append(" }");
        return sb2.toString();
    }

    public C8532j(int i11) {
        super(EnumC8531i.MAP);
        this.f36110e = new LinkedList();
        this.f36109d = new LinkedHashMap(i11);
    }
}
