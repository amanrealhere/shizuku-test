package p580yb;

import java.math.BigDecimal;
import java.util.Map;
import p523wb.AbstractC11434a;

/* JADX INFO: renamed from: yb.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12770e0 extends AbstractC11434a {

    /* JADX INFO: renamed from: a */
    public final String f47220a;

    /* JADX INFO: renamed from: b */
    public final int f47221b;

    /* JADX INFO: renamed from: c */
    public final String f47222c;

    public C12770e0(Map map) {
        if (!map.containsKey("executable")) {
            throw new IllegalArgumentException("Invalid credential source for PluggableAuth credentials.");
        }
        Map map2 = (Map) map.get("executable");
        if (!map2.containsKey("command")) {
            throw new IllegalArgumentException("The PluggableAuthCredentialSource is missing the required 'command' field.");
        }
        if (map2.containsKey("timeout_millis")) {
            Object obj = map2.get("timeout_millis");
            if (obj instanceof BigDecimal) {
                this.f47221b = ((BigDecimal) obj).intValue();
            } else if (map2.get("timeout_millis") instanceof Integer) {
                this.f47221b = ((Integer) obj).intValue();
            } else {
                this.f47221b = Integer.parseInt((String) obj);
            }
        } else {
            this.f47221b = 30000;
        }
        int i11 = this.f47221b;
        if (i11 < 5000 || i11 > 120000) {
            throw new IllegalArgumentException("The executable timeout must be between 5000 and 120000 milliseconds.");
        }
        this.f47220a = (String) map2.get("command");
        this.f47222c = (String) map2.get("output_file");
    }
}
