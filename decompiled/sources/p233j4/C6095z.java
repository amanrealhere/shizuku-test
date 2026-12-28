package p233j4;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: j4.z */
/* JADX INFO: loaded from: classes.dex */
public final class C6095z extends IOException {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27173a;

    /* JADX INFO: renamed from: b */
    public final Serializable f27174b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6095z(int i11, Exception exc, String str) {
        super(str);
        this.f27173a = i11;
        this.f27174b = exc;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        switch (this.f27173a) {
            case 1:
                return (RuntimeException) this.f27174b;
            case 2:
                return (GeneralSecurityException) this.f27174b;
            default:
                return super.getCause();
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        switch (this.f27173a) {
            case 0:
                return (String) this.f27174b;
            default:
                return super.getMessage();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6095z(String str) {
        super(str);
        this.f27173a = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6095z(FileNotFoundException fileNotFoundException) {
        super(fileNotFoundException);
        this.f27173a = 0;
        this.f27174b = "Encountered a [" + fileNotFoundException.getMessage() + "]. If you are trying to use DataStore during direct boot, this exception likely indicates that your DataStore file is not located in the Device Encrypted Storage and therefore is not available for write access during direct boot mode. DataStore to be used during direct boot must be initialized using `DataStoreFactory.createInDeviceProtectedStorage()`.";
    }
}
