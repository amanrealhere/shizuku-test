package p522w9;

import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: w9.sb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11302sb {
    /* JADX INFO: renamed from: a */
    public static IOException m20559a(File file, IOException iOException) {
        StringBuilder sb2 = new StringBuilder("Inoperable file:");
        try {
            sb2.append(" canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + ']');
        } catch (IOException unused) {
            sb2.append(" failed to attach additional metadata");
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return new IOException(string, iOException);
    }

    /* JADX INFO: renamed from: b */
    public static IOException m20560b(File file, IOException iOException) {
        File parentFile = file.getParentFile();
        if (parentFile != null && parentFile.exists()) {
            if (parentFile.isFile()) {
                if (parentFile.canRead()) {
                    return parentFile.canWrite() ? m20559a(file, iOException) : m20559a(file, iOException);
                }
                return parentFile.canWrite() ? m20559a(file, iOException) : m20559a(file, iOException);
            }
            if (parentFile.canRead()) {
                return parentFile.canWrite() ? m20559a(file, iOException) : m20559a(file, iOException);
            }
            return parentFile.canWrite() ? m20559a(file, iOException) : m20559a(file, iOException);
        }
        return m20559a(file, iOException);
    }
}
