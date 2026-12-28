package p388q7;

import java.util.Objects;

/* JADX INFO: renamed from: q7.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8527e {

    /* JADX INFO: renamed from: a */
    public final EnumC8531i f36105a;

    /* JADX INFO: renamed from: b */
    public C8538p f36106b;

    public AbstractC8527e(EnumC8531i enumC8531i) {
        this.f36105a = enumC8531i;
        Objects.requireNonNull(enumC8531i, "majorType is null");
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC8527e) {
            AbstractC8527e abstractC8527e = (AbstractC8527e) obj;
            EnumC8531i enumC8531i = abstractC8527e.f36105a;
            C8538p c8538p = this.f36106b;
            EnumC8531i enumC8531i2 = this.f36105a;
            if (c8538p != null) {
                return c8538p.equals(abstractC8527e.f36106b) && enumC8531i2 == enumC8531i;
            }
            if (abstractC8527e.f36106b == null && enumC8531i2 == enumC8531i) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f36105a, this.f36106b);
    }
}
