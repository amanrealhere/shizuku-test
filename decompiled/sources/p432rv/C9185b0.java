package p432rv;

import java.util.ArrayList;
import java.util.Map;
import mu.AbstractC7313b0;
import p489uw.C10473f;

/* JADX INFO: renamed from: rv.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9185b0 extends AbstractC9226t0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f38054a;

    /* JADX INFO: renamed from: b */
    public final Map f38055b;

    public C9185b0(ArrayList arrayList) {
        this.f38054a = arrayList;
        this.f38055b = AbstractC7313b0.m15645l(arrayList);
    }

    @Override // p432rv.AbstractC9226t0
    /* JADX INFO: renamed from: a */
    public final boolean mo18455a(C10473f c10473f) {
        return this.f38055b.containsKey(c10473f);
    }

    public final String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.f38054a + ')';
    }
}
