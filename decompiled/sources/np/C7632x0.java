package np;

import com.sec.spac.core.domain.model.Policies;
import java.util.Iterator;
import java.util.List;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7632x0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Iterator f32023H;

    /* JADX INFO: renamed from: L */
    public String f32024L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f32025M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C7608l1 f32026Q;

    /* JADX INFO: renamed from: X */
    public int f32027X;

    /* JADX INFO: renamed from: e */
    public Object f32028e;

    /* JADX INFO: renamed from: f */
    public Policies f32029f;

    /* JADX INFO: renamed from: s */
    public List f32030s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7632x0(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f32026Q = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f32025M = obj;
        this.f32027X |= Integer.MIN_VALUE;
        return this.f32026Q.m16117a(null, this);
    }
}
