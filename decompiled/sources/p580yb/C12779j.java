package p580yb;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Map;

/* JADX INFO: renamed from: yb.j */
/* JADX INFO: loaded from: classes.dex */
public final class C12779j implements Serializable {

    /* JADX INFO: renamed from: a */
    public final int f47278a;

    public C12779j(Map map) {
        if (!map.containsKey("token_lifetime_seconds")) {
            this.f47278a = 3600;
            return;
        }
        try {
            Object obj = map.get("token_lifetime_seconds");
            if (obj instanceof BigDecimal) {
                this.f47278a = ((BigDecimal) obj).intValue();
            } else if (map.get("token_lifetime_seconds") instanceof Integer) {
                this.f47278a = ((Integer) obj).intValue();
            } else {
                this.f47278a = Integer.parseInt((String) obj);
            }
            int i11 = this.f47278a;
            if (i11 < 600 || i11 > 43200) {
                throw new IllegalArgumentException("The \"token_lifetime_seconds\" field must be between 600 and 43200 seconds.");
            }
        } catch (ArithmeticException | NumberFormatException e2) {
            throw new IllegalArgumentException("Value of \"token_lifetime_seconds\" field could not be parsed into an integer.", e2);
        }
    }
}
