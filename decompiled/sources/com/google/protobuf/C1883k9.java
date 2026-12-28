package com.google.protobuf;

import ac.C0225k;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p511vw.C10849z;

/* JADX INFO: renamed from: com.google.protobuf.k9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1883k9 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7746a = 0;

    /* JADX INFO: renamed from: b */
    public int f7747b;

    /* JADX INFO: renamed from: c */
    public Iterator f7748c;

    /* JADX INFO: renamed from: d */
    public Object f7749d;

    public C1883k9(C1871j9 c1871j9) {
        this.f7749d = c1871j9;
        this.f7747b = c1871j9.f7679a.size();
    }

    /* JADX INFO: renamed from: a */
    public Iterator m4230a() {
        if (this.f7748c == null) {
            this.f7748c = ((C1871j9) this.f7749d).f7683e.entrySet().iterator();
        }
        return this.f7748c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f7746a) {
            case 0:
                int i11 = this.f7747b;
                return (i11 > 0 && i11 <= ((C1871j9) this.f7749d).f7679a.size()) || m4230a().hasNext();
            default:
                return this.f7747b > 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f7746a) {
            case 0:
                if (m4230a().hasNext()) {
                    return (Map.Entry) m4230a().next();
                }
                List list = ((C1871j9) this.f7749d).f7679a;
                int i11 = this.f7747b - 1;
                this.f7747b = i11;
                return (Map.Entry) list.get(i11);
            default:
                if (!((C0225k) this.f7749d).hasNext()) {
                    this.f7749d = new C0225k(((C2025w7) this.f7748c).m4723b());
                }
                this.f7747b--;
                return Byte.valueOf(((C0225k) this.f7749d).m554a());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f7746a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C1883k9(C10849z c10849z) {
        C2025w7 c2025w7 = new C2025w7(c10849z);
        this.f7748c = c2025w7;
        this.f7749d = new C0225k(c2025w7.m4723b());
        this.f7747b = c10849z.f43174b;
    }
}
