package org.bouncycastle.jcajce.provider.util;

import java.security.UnrecoverableKeyException;
import javax.crypto.IllegalBlockSizeException;

/* JADX INFO: loaded from: classes2.dex */
public class SecurityExceptions {
    /* JADX INFO: renamed from: a */
    public static IllegalBlockSizeException m16930a(Exception exc, String str) {
        return (IllegalBlockSizeException) new IllegalBlockSizeException(str).initCause(exc);
    }

    /* JADX INFO: renamed from: b */
    public static UnrecoverableKeyException m16931b(Exception exc, String str) {
        return (UnrecoverableKeyException) new UnrecoverableKeyException(str).initCause(exc);
    }
}
