package p433rx;

import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7312b;

/* JADX INFO: renamed from: rx.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9251b extends AbstractC7312b {

    /* JADX INFO: renamed from: c */
    public int f38173c = -1;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9252c f38174d;

    public C9251b(C9252c c9252c) {
        this.f38174d = c9252c;
    }

    @Override // mu.AbstractC7312b
    /* JADX INFO: renamed from: a */
    public final void mo15636a() {
        int i11;
        Object[] objArr;
        do {
            i11 = this.f38173c + 1;
            this.f38173c = i11;
            objArr = this.f38174d.f38175a;
            if (i11 >= objArr.length) {
                break;
            }
        } while (objArr[i11] == null);
        if (i11 >= objArr.length) {
            this.f30898a = 2;
            return;
        }
        Object obj = objArr[i11];
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
        this.f30899b = obj;
        this.f30898a = 1;
    }
}
