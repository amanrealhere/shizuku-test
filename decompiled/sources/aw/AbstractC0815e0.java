package aw;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: aw.e0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0815e0 extends AbstractC0837m0 {
    /* JADX INFO: renamed from: a */
    public abstract Object mo2316a();

    public final String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('(');
        if (this instanceof C0824h0) {
            string = "\"" + ((Object) ((C0824h0) this).f3806a) + '\"';
        } else {
            string = mo2316a().toString();
        }
        return AbstractC8471a.m17550k(sb2, string, ')');
    }
}
