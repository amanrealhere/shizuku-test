package androidx.compose.p017ui.input.pointer;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p517w1.C10918w;
import su.AbstractC9534h;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;", "Lc2/b1;", "Lw1/w;", "ui_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class SuspendPointerInputElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final Object f1416a;

    /* JADX INFO: renamed from: b */
    public final Object f1417b;

    /* JADX INFO: renamed from: c */
    public final AbstractC9534h f1418c;

    /* JADX WARN: Multi-variable type inference failed */
    public SuspendPointerInputElement(Object obj, Object obj2, Function2 function2, int i11) {
        obj2 = (i11 & 2) != 0 ? null : obj2;
        this.f1416a = obj;
        this.f1417b = obj2;
        this.f1418c = (AbstractC9534h) function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        return this.f1416a.equals(suspendPointerInputElement.f1416a) && AbstractC6405j.m14274b(this.f1417b, suspendPointerInputElement.f1417b) && this.f1418c == suspendPointerInputElement.f1418c;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        return new C10918w(this.f1418c, this.f1416a, this.f1417b);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C10918w c10918w = (C10918w) abstractC4518k;
        Object obj = c10918w.f43511Z;
        Object obj2 = this.f1416a;
        boolean z9 = !AbstractC6405j.m14274b(obj, obj2);
        c10918w.f43511Z = obj2;
        Object obj3 = c10918w.f43510V1;
        Object obj4 = this.f1417b;
        boolean z11 = AbstractC6405j.m14274b(obj3, obj4) ? z9 : true;
        c10918w.f43510V1 = obj4;
        if (z11) {
            c10918w.m20308w0();
        }
        c10918w.f43512h2 = this.f1418c;
    }

    public final int hashCode() {
        int iHashCode = this.f1416a.hashCode() * 31;
        Object obj = this.f1417b;
        return this.f1418c.hashCode() + ((iHashCode + (obj != null ? obj.hashCode() : 0)) * 961);
    }
}
