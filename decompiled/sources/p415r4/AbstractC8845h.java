package p415r4;

import android.system.ErrnoException;
import android.system.Os;
import java.io.FileDescriptor;

/* JADX INFO: renamed from: r4.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8845h {
    /* JADX INFO: renamed from: a */
    public static void m18125a(FileDescriptor fileDescriptor) throws ErrnoException {
        Os.close(fileDescriptor);
    }

    /* JADX INFO: renamed from: b */
    public static FileDescriptor m18126b(FileDescriptor fileDescriptor) throws ErrnoException {
        return Os.dup(fileDescriptor);
    }

    /* JADX INFO: renamed from: c */
    public static long m18127c(FileDescriptor fileDescriptor, long j11, int i11) throws ErrnoException {
        return Os.lseek(fileDescriptor, j11, i11);
    }
}
