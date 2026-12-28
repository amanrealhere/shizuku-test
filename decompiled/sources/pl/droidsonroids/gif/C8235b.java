package pl.droidsonroids.gif;

/* JADX INFO: renamed from: pl.droidsonroids.gif.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8235b extends AbstractRunnableC8241h {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f34752b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8236c f34753c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8235b(C8236c c8236c, C8236c c8236c2, int i11) {
        super(c8236c2);
        this.f34753c = c8236c;
        this.f34752b = i11;
    }

    @Override // pl.droidsonroids.gif.AbstractRunnableC8241h
    /* JADX INFO: renamed from: a */
    public final void mo17345a() {
        C8236c c8236c = this.f34753c;
        c8236c.f34771s.m17344r(this.f34752b, c8236c.f34767f);
        this.f34774a.f34760Y.sendEmptyMessageAtTime(-1, 0L);
    }
}
