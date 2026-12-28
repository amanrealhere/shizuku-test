package p431rt;

import java.util.Collections;
import java.util.List;
import p545x9.AbstractC11936x6;

/* JADX INFO: renamed from: rt.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C9172p {

    /* JADX INFO: renamed from: a */
    public static final C9158b f38041a;

    static {
        List list = Collections.EMPTY_LIST;
        if (!(list.size() <= 32)) {
            throw new IllegalStateException("Invalid size");
        }
        f38041a = new C9158b(Collections.unmodifiableList(list));
    }

    public C9172p(C9158b c9158b) {
        AbstractC11936x6.m21322a(c9158b, "parent");
    }
}
