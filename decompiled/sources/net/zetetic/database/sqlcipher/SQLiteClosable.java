package net.zetetic.database.sqlcipher;

import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SQLiteClosable implements Closeable {
    private int mReferenceCount = 1;

    public void acquireReference() {
        synchronized (this) {
            try {
                int i11 = this.mReferenceCount;
                if (i11 <= 0) {
                    throw new IllegalStateException("attempt to re-open an already-closed object: " + this);
                }
                this.mReferenceCount = i11 + 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        releaseReference();
    }

    public abstract void onAllReferencesReleased();

    @Deprecated
    public void onAllReferencesReleasedFromContainer() {
        onAllReferencesReleased();
    }

    public void releaseReference() {
        boolean z9;
        synchronized (this) {
            z9 = true;
            int i11 = this.mReferenceCount - 1;
            this.mReferenceCount = i11;
            if (i11 != 0) {
                z9 = false;
            }
        }
        if (z9) {
            onAllReferencesReleased();
        }
    }

    @Deprecated
    public void releaseReferenceFromContainer() {
        boolean z9;
        synchronized (this) {
            z9 = true;
            int i11 = this.mReferenceCount - 1;
            this.mReferenceCount = i11;
            if (i11 != 0) {
                z9 = false;
            }
        }
        if (z9) {
            onAllReferencesReleasedFromContainer();
        }
    }
}
