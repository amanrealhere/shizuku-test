package f00;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: f00.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4482h0 implements Enumeration {
    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return false;
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        throw new NoSuchElementException("Empty Enumeration");
    }
}
