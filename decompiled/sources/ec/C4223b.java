package ec;

import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ec.b */
/* JADX INFO: loaded from: classes.dex */
public final class C4223b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21349a;

    /* JADX INFO: renamed from: b */
    public String f21350b;

    /* JADX INFO: renamed from: a */
    public String m11691a(Collection collection) {
        Iterator it = collection.iterator();
        StringBuilder sb2 = new StringBuilder();
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb2.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb2.append((CharSequence) this.f21350b);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb2.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
            return sb2.toString();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public String toString() {
        switch (this.f21349a) {
            case 1:
                return AbstractC8471a.m17550k(new StringBuilder("<"), this.f21350b, '>');
            case 2:
                return this.f21350b;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C4223b(String str, int i11) {
        this.f21349a = i11;
        this.f21350b = str;
    }

    public C4223b(String str) {
        this.f21349a = 3;
        str.getClass();
        this.f21350b = str;
    }
}
