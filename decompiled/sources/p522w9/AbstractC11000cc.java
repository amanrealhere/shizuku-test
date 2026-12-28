package p522w9;

import com.sec.spac.core.domain.model.Policies;
import com.sec.spac.core.domain.model.tuf.TufConfiguration;
import io.C5692e;
import java.util.List;
import mu.AbstractC7332o;
import p376pp.C8250i;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: w9.cc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11000cc {
    /* JADX INFO: renamed from: a */
    public static TufConfiguration m20351a(C5692e c5692e) throws C8250i {
        Policies policiesM20654a = AbstractC11392xb.m20654a(c5692e);
        List tufEndpoints = policiesM20654a.getTufEndpoints();
        if (tufEndpoints.isEmpty()) {
            throw new C8250i("No tuf_endpoint values in policy server response", 0);
        }
        String strConcat = (String) AbstractC7332o.m15720H(tufEndpoints);
        if (!AbstractC12172v.m21686g(strConcat, "/", false)) {
            strConcat = strConcat.concat("/");
        }
        return new TufConfiguration(strConcat, tufEndpoints, policiesM20654a.getTlogEndpoints(), null, null, policiesM20654a, policiesM20654a.getRevocationList());
    }
}
