package p433rx;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p295lx.C6990h;

/* JADX INFO: renamed from: rx.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9252c extends AbstractC9250a {

    /* JADX INFO: renamed from: a */
    public Object[] f38175a;

    /* JADX INFO: renamed from: b */
    public int f38176b;

    @Override // p433rx.AbstractC9250a
    /* JADX INFO: renamed from: e */
    public final int mo18492e() {
        return this.f38176b;
    }

    @Override // p433rx.AbstractC9250a
    /* JADX INFO: renamed from: f */
    public final void mo18493f(int i11, C6990h c6990h) {
        Object[] objArr = this.f38175a;
        if (objArr.length <= i11) {
            int length = objArr.length;
            do {
                length *= 2;
            } while (length <= i11);
            Object[] objArrCopyOf = Arrays.copyOf(this.f38175a, length);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
            this.f38175a = objArrCopyOf;
        }
        Object[] objArr2 = this.f38175a;
        if (objArr2[i11] == null) {
            this.f38176b++;
        }
        objArr2[i11] = c6990h;
    }

    @Override // p433rx.AbstractC9250a
    public final Object get(int i11) {
        return AbstractC7329l.m15709z(i11, this.f38175a);
    }

    @Override // p433rx.AbstractC9250a, java.lang.Iterable
    public final Iterator iterator() {
        return new C9251b(this);
    }
}
