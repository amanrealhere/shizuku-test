package p594yr;

import java.net.SocketAddress;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p403qr.C8672v;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: yr.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C12859j {

    /* JADX INFO: renamed from: a */
    public final Collection f47580a;

    /* JADX INFO: renamed from: b */
    public final int f47581b;

    public C12859j(C8672v c8672v) {
        AbstractC12580pf.m22112i(c8672v, "eag");
        List list = c8672v.f36469a;
        if (list.size() < 10) {
            this.f47580a = list;
        } else {
            this.f47580a = new HashSet(list);
        }
        Iterator it = list.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((SocketAddress) it.next()).hashCode();
        }
        this.f47581b = iHashCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12859j)) {
            return false;
        }
        C12859j c12859j = (C12859j) obj;
        Collection collection = c12859j.f47580a;
        if (c12859j.f47581b == this.f47581b) {
            int size = collection.size();
            Collection<?> collection2 = this.f47580a;
            if (size == collection2.size()) {
                return collection.containsAll(collection2);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f47581b;
    }

    public final String toString() {
        return this.f47580a.toString();
    }
}
