package p268kt;

import java.nio.charset.MalformedInputException;

/* JADX INFO: renamed from: kt.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6437b extends MalformedInputException {

    /* JADX INFO: renamed from: a */
    public final String f28221a;

    public C6437b(String str) {
        super(0);
        this.f28221a = str;
    }

    @Override // java.nio.charset.MalformedInputException, java.lang.Throwable
    public final String getMessage() {
        return this.f28221a;
    }
}
