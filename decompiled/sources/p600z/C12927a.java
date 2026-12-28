package p600z;

import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: z.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12927a implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public int f47833a;

    /* JADX INFO: renamed from: b */
    public int f47834b;

    /* JADX INFO: renamed from: c */
    public boolean f47835c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f47836d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f47837e;

    public C12927a(int i11) {
        this.f47833a = i11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f47834b < this.f47833a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objM22432f;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f47834b;
        switch (this.f47836d) {
            case 0:
                objM22432f = ((C12935e) this.f47837e).m22432f(i11);
                break;
            case 1:
                objM22432f = ((C12935e) this.f47837e).m22435i(i11);
                break;
            default:
                objM22432f = ((C12937f) this.f47837e).f47854b[i11];
                break;
        }
        this.f47834b++;
        this.f47835c = true;
        return objM22432f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f47835c) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i11 = this.f47834b - 1;
        this.f47834b = i11;
        switch (this.f47836d) {
            case 0:
                ((C12935e) this.f47837e).m22433g(i11);
                break;
            case 1:
                ((C12935e) this.f47837e).m22433g(i11);
                break;
            default:
                ((C12937f) this.f47837e).m22426e(i11);
                break;
        }
        this.f47833a--;
        this.f47835c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C12927a(C12937f c12937f) {
        this(c12937f.f47855c);
        this.f47836d = 2;
        this.f47837e = c12937f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C12927a(C12935e c12935e, int i11) {
        this(c12935e.f47858c);
        this.f47836d = i11;
        switch (i11) {
            case 1:
                this.f47837e = c12935e;
                this(c12935e.f47858c);
                break;
            default:
                this.f47837e = c12935e;
                break;
        }
    }
}
