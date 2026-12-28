package np;

import com.sec.spac.core.data.local.p075db.model.LTTModel;
import com.sec.spac.core.domain.model.StagedFptCredentials;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: np.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C7588f {

    /* JADX INFO: renamed from: a */
    public final LTTModel f31756a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f31757b;

    /* JADX INFO: renamed from: c */
    public final StagedFptCredentials f31758c;

    public C7588f(LTTModel lTTModel, ArrayList arrayList, StagedFptCredentials fpt) {
        AbstractC6405j.m14278f(fpt, "fpt");
        this.f31756a = lTTModel;
        this.f31757b = arrayList;
        this.f31758c = fpt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7588f)) {
            return false;
        }
        C7588f c7588f = (C7588f) obj;
        return this.f31756a.equals(c7588f.f31756a) && this.f31757b.equals(c7588f.f31757b) && AbstractC6405j.m14274b(this.f31758c, c7588f.f31758c);
    }

    public final int hashCode() {
        return this.f31758c.hashCode() + ((this.f31757b.hashCode() + (this.f31756a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "StagedCredentialChain(ltt=" + this.f31756a + ", otts=" + this.f31757b + ", fpt=" + this.f31758c + ")";
    }
}
