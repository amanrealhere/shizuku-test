package p462tu;

import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7318e;
import mu.AbstractC7329l;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: tu.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9887a extends AbstractC7318e implements EnumEntries, Serializable {

    /* JADX INFO: renamed from: a */
    public final Enum[] f40550a;

    public C9887a(Enum[] entries) {
        AbstractC6405j.m14278f(entries, "entries");
        this.f40550a = entries;
    }

    @Override // mu.AbstractC7310a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r5 = (Enum) obj;
        return ((Enum) AbstractC7329l.m15709z(r5.ordinal(), this.f40550a)) == r5;
    }

    @Override // mu.AbstractC7310a
    /* JADX INFO: renamed from: e */
    public final int mo13558e() {
        return this.f40550a.length;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        Enum[] enumArr = this.f40550a;
        int length = enumArr.length;
        if (i11 < 0 || i11 >= length) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, length, "index: ", ", size: "));
        }
        return enumArr[i11];
    }

    @Override // mu.AbstractC7318e, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        int iOrdinal = r5.ordinal();
        if (((Enum) AbstractC7329l.m15709z(iOrdinal, this.f40550a)) == r5) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // mu.AbstractC7318e, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        int iOrdinal = r5.ordinal();
        if (((Enum) AbstractC7329l.m15709z(iOrdinal, this.f40550a)) == r5) {
            return iOrdinal;
        }
        return -1;
    }
}
