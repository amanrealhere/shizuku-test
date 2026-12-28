package p570y0;

/* JADX INFO: renamed from: y0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C12200m extends AbstractC12199l {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f46185d;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f46185d) {
            case 0:
                int i11 = this.f46184c;
                this.f46184c = i11 + 2;
                Object[] objArr = this.f46182a;
                return new C12188a(0, objArr[i11], objArr[i11 + 1]);
            case 1:
                int i12 = this.f46184c;
                this.f46184c = i12 + 2;
                return this.f46182a[i12];
            default:
                int i13 = this.f46184c;
                this.f46184c = i13 + 2;
                return this.f46182a[i13 + 1];
        }
    }
}
