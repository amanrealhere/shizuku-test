package p388q7;

import java.util.Objects;

/* JADX INFO: renamed from: q7.n */
/* JADX INFO: loaded from: classes.dex */
public class C8536n extends AbstractC8527e {

    /* JADX INFO: renamed from: d */
    public static final C8536n f36118d = new C8536n(EnumC8537o.BREAK);

    /* JADX INFO: renamed from: c */
    public final EnumC8537o f36119c;

    public C8536n(EnumC8537o enumC8537o) {
        super(EnumC8531i.SPECIAL);
        Objects.requireNonNull(enumC8537o);
        this.f36119c = enumC8537o;
    }

    @Override // p388q7.AbstractC8527e
    public boolean equals(Object obj) {
        if (obj instanceof C8536n) {
            C8536n c8536n = (C8536n) obj;
            if (super.equals(obj) && this.f36119c == c8536n.f36119c) {
                return true;
            }
        }
        return false;
    }

    @Override // p388q7.AbstractC8527e
    public int hashCode() {
        return Objects.hashCode(this.f36119c) ^ super.hashCode();
    }

    public String toString() {
        return this.f36119c.name();
    }
}
