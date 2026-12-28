package p032bc;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: bc.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1096a implements Serializable {
    public final boolean equals(Object obj) {
        if (!(obj instanceof C1096a)) {
            return false;
        }
        Charset charset = StandardCharsets.UTF_8;
        return charset.equals(charset);
    }

    public final int hashCode() {
        return C1096a.class.hashCode() ^ StandardCharsets.UTF_8.hashCode();
    }

    public final String toString() {
        return "Funnels.stringFunnel(" + StandardCharsets.UTF_8.name() + ")";
    }
}
