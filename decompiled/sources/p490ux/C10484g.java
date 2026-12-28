package p490ux;

import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p433rx.C9264o;

/* JADX INFO: renamed from: ux.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C10484g implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41937a;

    /* JADX INFO: renamed from: b */
    public boolean f41938b = true;

    /* JADX INFO: renamed from: c */
    public final Object f41939c;

    public /* synthetic */ C10484g(int i11, Object obj) {
        this.f41937a = i11;
        this.f41939c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f41937a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f41938b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f41937a) {
            case 0:
                if (!this.f41938b) {
                    throw new NoSuchElementException();
                }
                this.f41938b = false;
                return this.f41939c;
            case 1:
                if (!this.f41938b) {
                    throw new NoSuchElementException();
                }
                this.f41938b = false;
                return this.f41939c;
            default:
                if (!this.f41938b) {
                    throw new NoSuchElementException();
                }
                this.f41938b = false;
                return ((C9264o) this.f41939c).f38205a;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f41937a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
