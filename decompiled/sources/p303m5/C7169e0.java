package p303m5;

import androidx.recyclerview.widget.RecyclerView;
import p083d4.C3861b;
import p367p5.C8148m0;
import p367p5.C8150n0;

/* JADX INFO: renamed from: m5.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7169e0 extends C8150n0 {

    /* JADX INFO: renamed from: c */
    public final RecyclerView f30470c;

    /* JADX INFO: renamed from: d */
    public final C8148m0 f30471d;

    /* JADX INFO: renamed from: e */
    public final C7167d0 f30472e;

    public C7169e0(RecyclerView recyclerView) {
        super(recyclerView);
        this.f30471d = this.f34463b;
        this.f30472e = new C7167d0(this);
        this.f30470c = recyclerView;
    }

    @Override // p367p5.C8150n0
    /* JADX INFO: renamed from: a */
    public final C3861b mo15508a() {
        return this.f30472e;
    }
}
