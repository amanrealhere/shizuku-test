package p236j7;

/* JADX INFO: renamed from: j7.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6108b extends Throwable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27203a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6108b(String str, int i11) {
        super(str);
        this.f27203a = i11;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        int i11 = this.f27203a;
        synchronized (this) {
            switch (i11) {
                case 0:
                    break;
                case 1:
                    break;
                default:
                    break;
            }
            return this;
        }
    }
}
