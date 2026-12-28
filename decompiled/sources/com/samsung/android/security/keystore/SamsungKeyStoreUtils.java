package com.samsung.android.security.keystore;

import java.security.KeyStoreException;
import java.security.ProviderException;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class SamsungKeyStoreUtils {
    private static final String TAG = "SamsungKeyStoreUtils";

    @Deprecated
    public SamsungKeyStoreUtils() {
    }

    @Deprecated
    public Iterable<byte[]> SamsungAttestKey(String str, byte[] bArr) throws ProviderException, IllegalArgumentException, NullPointerException {
        throw new ProviderException("SamsungKeyStoreUtils is Deprecated, use AttestationUtils");
    }

    @Deprecated
    public Iterable<byte[]> SamsungAttestKeyDeviceIds(String str, byte[] bArr) throws DeviceIdAttestationException, ProviderException, IllegalArgumentException, NullPointerException {
        throw new ProviderException("SamsungKeyStoreUtils is Deprecated, use AttestationUtils");
    }

    @Deprecated
    public void storeCertificateChain(String str, Iterable<byte[]> iterable) throws ProviderException, KeyStoreException, NullPointerException {
        throw new ProviderException("SamsungKeyStoreUtils is Deprecated, use AttestationUtils");
    }
}
