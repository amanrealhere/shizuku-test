package p578y9;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import p334o2.C7783n;
import p475ub.C10358s;
import p580yb.AbstractC12764b0;
import p580yb.C12761a;

/* JADX INFO: renamed from: y9.ie */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12454ie {
    /* JADX INFO: renamed from: a */
    public static C7783n m21967a(C10358s c10358s) throws IOException {
        Long lValueOf;
        List listAsList;
        long jLongValue;
        String strM22272d = AbstractC12764b0.m22272d(c10358s, "access_token", "Error parsing token response.");
        AbstractC12764b0.m22272d(c10358s, "issued_token_type", "Error parsing token response.");
        AbstractC12764b0.m22272d(c10358s, "token_type", "Error parsing token response.");
        if (c10358s.containsKey("expires_in")) {
            Object obj = c10358s.get("expires_in");
            if (obj == null) {
                throw new IOException(String.format(AbstractC12764b0.f47208e, "Error parsing token response.", "expires_in"));
            }
            if (obj instanceof BigDecimal) {
                jLongValue = ((BigDecimal) obj).longValueExact();
            } else {
                if (!(obj instanceof Long)) {
                    throw new IOException(String.format(AbstractC12764b0.f47209f, "Error parsing token response.", "long", "expires_in"));
                }
                jLongValue = ((Long) obj).longValue();
            }
            lValueOf = Long.valueOf(jLongValue);
        } else {
            lValueOf = null;
        }
        if (c10358s.containsKey("refresh_token")) {
            AbstractC12764b0.m22272d(c10358s, "refresh_token", "Error parsing token response.");
        }
        if (c10358s.containsKey("scope") && (listAsList = Arrays.asList(AbstractC12764b0.m22272d(c10358s, "scope", "Error parsing token response.").trim().split("\\s+"))) != null) {
            new ArrayList(listAsList);
        }
        C7783n c7783n = new C7783n();
        Long lValueOf2 = lValueOf == null ? null : Long.valueOf((lValueOf.longValue() * 1000) + System.currentTimeMillis());
        c7783n.f32546a = new C12761a(strM22272d, lValueOf2 != null ? new Date(lValueOf2.longValue()) : null);
        return c7783n;
    }
}
