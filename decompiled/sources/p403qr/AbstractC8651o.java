package p403qr;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: renamed from: qr.o */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8651o {

    /* JADX INFO: renamed from: a */
    public static final AbstractC8654p f36421a;

    static {
        AbstractC8654p c8609a2;
        AtomicReference atomicReference = new AtomicReference();
        try {
            c8609a2 = (AbstractC8654p) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(AbstractC8654p.class).getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e2) {
            atomicReference.set(e2);
            c8609a2 = new C8609a2();
        } catch (Exception e11) {
            throw new RuntimeException("Storage override failed to initialize", e11);
        }
        f36421a = c8609a2;
        Throwable th2 = (Throwable) atomicReference.get();
        if (th2 != null) {
            C8657q.f36422c.log(Level.FINE, "Storage override doesn't exist. Using default", th2);
        }
    }
}
