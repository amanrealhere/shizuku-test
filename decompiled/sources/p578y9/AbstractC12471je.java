package p578y9;

/* JADX INFO: renamed from: y9.je */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12471je {
    /* JADX INFO: renamed from: a */
    public static void m21986a(Throwable th2) {
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }
}
