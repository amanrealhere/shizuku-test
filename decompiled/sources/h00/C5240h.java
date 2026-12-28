package h00;

/* JADX INFO: renamed from: h00.h */
/* JADX INFO: loaded from: classes2.dex */
public class C5240h extends Exception {

    /* JADX INFO: renamed from: a */
    public final Exception f24424a;

    public C5240h(Exception exc, String str) {
        super(str);
        this.f24424a = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f24424a;
    }
}
