package com.samsung.android.security.keystore;

import android.annotation.NonNull;
import android.app.ActivityThread;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.hardware.security.keymint.Certificate;
import android.hardware.security.keymint.KeyParameter;
import android.hardware.security.keymint.KeyParameterValue;
import android.os.Build;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.ServiceSpecificException;
import android.security.KeyStore2;
import android.security.KeyStoreException;
import android.security.keymaster.KeymasterDefs;
import android.security.keystore.KeyGenParameterSpec;
import android.security.samsungattestation.ISamsungAttestation;
import android.system.keystore2.KeyDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.ProviderException;
import java.security.PublicKey;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import javax.security.auth.x500.X500Principal;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class AttestationUtils {
    public static final String DEFAULT_KEYSTORE = "AndroidKeyStore";
    private static final int KEYMASTER_VERSION_SUPPORT_INTEGRITY_STATUS = 2;
    public static final String PUBKEY_DIGEST_ALGORITHM = "SHA-256";
    private static final String SAMSUNG_ATTESTESTATION_DEVICE_IDS_ROOT = "samsungDeviceIds";
    private static final String SAMSUNG_ATTESTESTATION_ROOT = "samsung";
    private static final String TAG = "AttestationUtils";
    private static final int VALIDATE_CERTIFICATE_SIZE = 3;
    private static final String separator = ":";
    private ISamsungAttestation mSamsungAttestationBinder = null;
    private final KeyStore2 mKeyStore = KeyStore2.getInstance();

    @FunctionalInterface
    public interface checkedRemoteRequest<R> {
        R execute(ISamsungAttestation iSamsungAttestation) throws RemoteException;
    }

    private KeyParameter[] constructAttestationArguments(AttestParameterSpec attestParameterSpec) throws IllegalArgumentException, NullPointerException {
        if (attestParameterSpec == null) {
            throw new IllegalArgumentException("constructAttestationArguments : AttestParameterSpec is null");
        }
        String keystoreAlias = attestParameterSpec.getKeyGenParameterSpec().getKeystoreAlias();
        byte[] challenge = attestParameterSpec.getChallenge();
        X500Principal certificateSubject = attestParameterSpec.getCertificateSubject();
        if (TextUtils.isEmpty(keystoreAlias)) {
            throw new NullPointerException("constructAttestationArguments : alias == null");
        }
        if (challenge == null) {
            throw new IllegalArgumentException("constructAttestationArguments : The challenge cannot be null");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(makeBytes(-1879047484, attestParameterSpec.getChallenge()));
        if (attestParameterSpec.isDeviceAttestation()) {
            arrayList.add(makeBytes(-1879046090, SAMSUNG_ATTESTESTATION_DEVICE_IDS_ROOT.getBytes(StandardCharsets.UTF_8)));
        } else {
            arrayList.add(makeBytes(-1879046090, SAMSUNG_ATTESTESTATION_ROOT.getBytes(StandardCharsets.UTF_8)));
        }
        if (certificateSubject != null && !TextUtils.isEmpty(certificateSubject.getName("RFC1779"))) {
            arrayList.add(makeBytes(-1879046089, certificateSubject.getName("RFC1779").getBytes(StandardCharsets.UTF_8)));
        }
        if (attestParameterSpec.isVerifiableIntegrity()) {
            arrayList.add(makeBool(1879050494));
            Application applicationCurrentApplication = ActivityThread.currentApplication();
            if (applicationCurrentApplication != null) {
                String packageName = attestParameterSpec.getPackageName();
                if (TextUtils.isEmpty(packageName)) {
                    packageName = applicationCurrentApplication.getPackageName();
                }
                byte[] bytesAuthenticatePackage = getBytesAuthenticatePackage(packageName, applicationCurrentApplication);
                if (bytesAuthenticatePackage != null) {
                    arrayList.add(makeBytes(-1879045889, bytesAuthenticatePackage));
                } else {
                    Log.w(TAG, "constructAttestationArguments : Auth package byte is null");
                }
            } else {
                Log.w(TAG, "constructAttestationArguments : could not found application");
            }
        }
        if (attestParameterSpec.isDevicePropertiesAttestationIncluded()) {
            String str = Build.BRAND;
            Charset charset = StandardCharsets.UTF_8;
            arrayList.add(makeBytes(-1879047482, str.getBytes(charset)));
            arrayList.add(makeBytes(-1879047481, Build.DEVICE.getBytes(charset)));
            arrayList.add(makeBytes(-1879047480, Build.PRODUCT.getBytes(charset)));
            arrayList.add(makeBytes(-1879047476, Build.MANUFACTURER.getBytes(charset)));
            arrayList.add(makeBytes(-1879047475, Build.MODEL.getBytes(charset)));
        }
        if (attestParameterSpec.isSAKUidRequired()) {
            Log.w(TAG, "constructAttestationArguments : set SAK UID required");
            arrayList.add(makeBool(1879050692));
        }
        String extendedKeyUsage = attestParameterSpec.getExtendedKeyUsage();
        if (extendedKeyUsage != null) {
            Log.w(TAG, "constructAttestationArguments : EKU is setted with ".concat(extendedKeyUsage));
            arrayList.add(makeBytes(-1879046087, extendedKeyUsage.getBytes(StandardCharsets.UTF_8)));
        }
        return (KeyParameter[]) arrayList.toArray(new KeyParameter[arrayList.size()]);
    }

    private byte[] getBytesAuthenticatePackage(String str, Application application) {
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "packageName is null");
            return null;
        }
        PublicKey[] packagePublicKeys = getPackagePublicKeys(str, application);
        if (packagePublicKeys == null) {
            Log.w(TAG, "pubKeys is null");
            return str.getBytes(StandardCharsets.UTF_8);
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(bytes, 0, bytes.length);
        for (PublicKey publicKey : packagePublicKeys) {
            byte[] bytes2 = separator.getBytes(StandardCharsets.UTF_8);
            byteArrayOutputStream.write(bytes2, 0, bytes2.length);
            byte[] bArrEncode = Base64.getEncoder().encode(sha256(publicKey.toString()));
            byteArrayOutputStream.write(bArrEncode, 0, bArrEncode.length);
        }
        return byteArrayOutputStream.toByteArray();
    }

    private static KeyStoreException getKeyStoreException(int i11) {
        if (i11 <= 0) {
            return i11 != -16 ? new KeyStoreException(i11, KeymasterDefs.getErrorMessage(i11)) : new KeyStoreException(i11, "Invalid user authentication validity duration");
        }
        if (i11 == 2) {
            return new KeyStoreException(i11, "User authentication required");
        }
        if (i11 == 3) {
            return new KeyStoreException(i11, "Keystore not initialized");
        }
        if (i11 == 4) {
            return new KeyStoreException(i11, "System error");
        }
        if (i11 == 6) {
            return new KeyStoreException(i11, "Permission denied");
        }
        if (i11 == 7) {
            return new KeyStoreException(i11, "Key not found");
        }
        if (i11 != 8) {
            return i11 != 17 ? new KeyStoreException(i11, String.valueOf(i11)) : new KeyStoreException(i11, "Key permanently invalidated");
        }
        return new KeyStoreException(i11, "Key blob corrupted");
    }

    private PublicKey[] getPackagePublicKeys(String str, Application application) throws ProviderException {
        try {
            PackageInfo packageInfo = application.getPackageManager().getPackageInfo(str, 134217728);
            if (packageInfo == null) {
                Log.w(TAG, "pkgInfo is null");
                return null;
            }
            Signature[] apkContentsSigners = packageInfo.signingInfo.getApkContentsSigners();
            PublicKey[] publicKeyArr = new PublicKey[apkContentsSigners.length];
            int i11 = 0;
            for (Signature signature : apkContentsSigners) {
                try {
                    publicKeyArr[i11] = signature.getPublicKey();
                    i11++;
                } catch (CertificateException e2) {
                    e2.printStackTrace();
                    return null;
                }
            }
            return publicKeyArr;
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private synchronized ISamsungAttestation getSamsungAttestationService() {
        try {
            if (this.mSamsungAttestationBinder == null) {
                this.mSamsungAttestationBinder = ISamsungAttestation.Stub.asInterface(ServiceManager.checkService("android.security.samsungattestation"));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.mSamsungAttestationBinder;
    }

    private <R> R handleRemoteExceptionSamsungAttestation(@NonNull checkedRemoteRequest<R> checkedremoterequest) throws KeyStoreException {
        try {
            return checkedremoterequest.execute(getSamsungAttestationService());
        } catch (RemoteException e2) {
            Log.e(TAG, "Cannot connect to SamsungKeystore daemon.", e2);
            throw new KeyStoreException(4, "");
        } catch (ServiceSpecificException e11) {
            Log.e(TAG, "KeyStore exception", e11);
            throw new KeyStoreException(e11.errorCode, "");
        }
    }

    private boolean isPrivateKeyEntry(String str) throws java.security.KeyStoreException, NullPointerException {
        if (TextUtils.isEmpty(str)) {
            throw new NullPointerException("alias == null");
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.isKeyEntry(str);
        } catch (IOException | java.security.KeyStoreException | NoSuchAlgorithmException | CertificateException e2) {
            e2.printStackTrace();
            throw new java.security.KeyStoreException(e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Certificate[] lambda$tryAttestation$0(KeyDescriptor keyDescriptor, KeyParameter[] keyParameterArr, ISamsungAttestation iSamsungAttestation) throws RemoteException {
        return iSamsungAttestation.attestKey(keyDescriptor, keyParameterArr);
    }

    @NonNull
    public static KeyParameter makeBool(int i11) {
        if (KeymasterDefs.getTagType(i11) != 1879048192) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Not a boolean tag: "));
        }
        KeyParameter keyParameter = new KeyParameter();
        keyParameter.tag = i11;
        keyParameter.value = KeyParameterValue.boolValue(true);
        return keyParameter;
    }

    @NonNull
    public static KeyParameter makeBytes(int i11, @NonNull byte[] bArr) {
        if (KeymasterDefs.getTagType(i11) != -1879048192) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Not a bytes tag: "));
        }
        KeyParameter keyParameter = new KeyParameter();
        keyParameter.tag = i11;
        keyParameter.value = KeyParameterValue.blob(bArr);
        return keyParameter;
    }

    private KeyDescriptor makeKeyDescriptor(@NonNull String str) {
        KeyDescriptor keyDescriptor = new KeyDescriptor();
        keyDescriptor.domain = 0;
        keyDescriptor.nspace = -1L;
        keyDescriptor.alias = str;
        keyDescriptor.blob = null;
        return keyDescriptor;
    }

    private byte[] sha256(String str) throws ProviderException, NullPointerException {
        if (TextUtils.isEmpty(str)) {
            throw new NullPointerException("msg == null");
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(PUBKEY_DIGEST_ALGORITHM);
            messageDigest.update(str.getBytes(StandardCharsets.UTF_8));
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e2) {
            throw new ProviderException("NoSuchAlgorithmException : " + e2.getMessage());
        }
    }

    private Collection<byte[]> tryAttestation(String str, final KeyParameter[] keyParameterArr) throws DeviceIdAttestationException, ProviderException, NullPointerException {
        ArrayList arrayList = new ArrayList();
        try {
            final KeyDescriptor keyDescriptorMakeKeyDescriptor = makeKeyDescriptor(str);
            Certificate[] certificateArr = (Certificate[]) handleRemoteExceptionSamsungAttestation(new checkedRemoteRequest() { // from class: com.samsung.android.security.keystore.a
                @Override // com.samsung.android.security.keystore.AttestationUtils.checkedRemoteRequest
                public final Object execute(ISamsungAttestation iSamsungAttestation) {
                    return AttestationUtils.lambda$tryAttestation$0(keyDescriptorMakeKeyDescriptor, keyParameterArr, iSamsungAttestation);
                }
            });
            if (certificateArr == null) {
                throw new NullPointerException("chain == null");
            }
            for (Certificate certificate : certificateArr) {
                arrayList.add(certificate.encodedCertificate);
            }
            if (arrayList.size() >= 3) {
                return arrayList;
            }
            throw new ProviderException("Attestation certificate chain contained " + arrayList.size() + " entries. At least three are required.");
        } catch (KeyStoreException e2) {
            if (e2.getErrorCode() == -66) {
                throw new DeviceIdAttestationException("Failed to generate attestation certificate chain with deviceId", getKeyStoreException(e2.getErrorCode()));
            }
            throw new ProviderException("Failed to generate attestation certificate chain", getKeyStoreException(e2.getErrorCode()));
        }
    }

    public Iterable<byte[]> attestDevice(String str, byte[] bArr) throws DeviceIdAttestationException, ProviderException, IllegalArgumentException, NullPointerException {
        return attestDevice(new AttestParameterSpec.Builder(str, bArr).setDeviceAttestation(true).build());
    }

    public Iterable<byte[]> attestKey(String str, byte[] bArr) throws ProviderException, IllegalArgumentException, NullPointerException {
        return attestKey(new AttestParameterSpec.Builder(str, bArr).build());
    }

    public void deleteKey(String str) throws java.security.KeyStoreException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry(str);
        } catch (IOException | java.security.KeyStoreException | NoSuchAlgorithmException | CertificateException e2) {
            e2.printStackTrace();
            throw new java.security.KeyStoreException(e2.getMessage());
        }
    }

    public KeyPair generateKeyPair(String str, byte[] bArr) throws ProviderException, IllegalArgumentException, NullPointerException {
        return generateKeyPair(new AttestParameterSpec.Builder(str, bArr).build());
    }

    public java.security.cert.Certificate[] getCertificateChain(String str) {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.getCertificateChain(str);
        } catch (IOException | java.security.KeyStoreException | NoSuchAlgorithmException | CertificateException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public Key getKey(String str) throws java.security.KeyStoreException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.getKey(str, null);
        } catch (IOException | java.security.KeyStoreException | NoSuchAlgorithmException | UnrecoverableKeyException | CertificateException e2) {
            e2.printStackTrace();
            throw new java.security.KeyStoreException(e2.getMessage());
        }
    }

    public boolean isSupportDevicePropertiesAttestation(Context context) {
        return context.getPackageManager().hasSystemFeature("samsung.software.device_id_attestation");
    }

    public boolean isSupportSAKUidRequired(Context context) {
        return context.getPackageManager().hasSystemFeature("samsung.software.sakm_uid");
    }

    public void storeCertificateChain(String str, Iterable<byte[]> iterable) throws ProviderException, java.security.KeyStoreException, NullPointerException {
        if (!isPrivateKeyEntry(str)) {
            throw new java.security.KeyStoreException("Entry exists and is not a trusted certificate");
        }
        if (iterable == null) {
            throw new NullPointerException("iterable == null");
        }
        Iterator<byte[]> it = iterable.iterator();
        if (!it.hasNext()) {
            Log.e(TAG, "there is no cert chain byte");
            return;
        }
        byte[] next = it.next();
        if (it.hasNext()) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (it.hasNext()) {
                byte[] next2 = it.next();
                byteArrayOutputStream.write(next2, 0, next2.length);
            }
            try {
                this.mKeyStore.updateSubcomponents(makeKeyDescriptor(str), next, byteArrayOutputStream.toByteArray());
            } catch (KeyStoreException e2) {
                e2.printStackTrace();
                throw new java.security.KeyStoreException(e2.getMessage());
            }
        }
    }

    public Iterable<byte[]> attestKey(AttestParameterSpec attestParameterSpec) throws ProviderException, IllegalArgumentException, NullPointerException {
        KeyParameter[] keyParameterArrConstructAttestationArguments = constructAttestationArguments(attestParameterSpec);
        try {
            if (attestParameterSpec.isDeviceAttestation()) {
                return attestDevice(attestParameterSpec);
            }
            return tryAttestation(attestParameterSpec.getKeyGenParameterSpec().getKeystoreAlias(), keyParameterArrConstructAttestationArguments);
        } catch (DeviceIdAttestationException e2) {
            throw new IllegalArgumentException("Incompatible argument detected: " + e2.getMessage());
        }
    }

    public KeyPair generateKeyPair(AttestParameterSpec attestParameterSpec) throws ProviderException, IllegalArgumentException, NullPointerException {
        Iterable<byte[]> iterableAttestKey;
        if (attestParameterSpec != null) {
            KeyGenParameterSpec keyGenParameterSpec = attestParameterSpec.getKeyGenParameterSpec();
            String keystoreAlias = keyGenParameterSpec.getKeystoreAlias();
            if (!TextUtils.isEmpty(keystoreAlias) && keyGenParameterSpec.getUid() == -1) {
                try {
                    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(attestParameterSpec.getAlgorithm(), "AndroidKeyStore");
                    keyPairGenerator.initialize(keyGenParameterSpec);
                    KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                    if (attestParameterSpec.isDeviceAttestation()) {
                        iterableAttestKey = attestDevice(attestParameterSpec);
                    } else {
                        iterableAttestKey = attestKey(attestParameterSpec);
                    }
                    storeCertificateChain(keystoreAlias, iterableAttestKey);
                    return keyPairGenerateKeyPair;
                } catch (DeviceIdAttestationException | IllegalStateException | InvalidAlgorithmParameterException | java.security.KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException e2) {
                    e2.printStackTrace();
                    throw new ProviderException(e2.getMessage());
                }
            }
            throw new ProviderException("Cannot generate key pair with empty alias or specified uid.");
        }
        throw new IllegalArgumentException("AttestParameterSpec is null");
    }

    public Iterable<byte[]> attestDevice(AttestParameterSpec attestParameterSpec) throws DeviceIdAttestationException, ProviderException, IllegalArgumentException, NullPointerException {
        return tryAttestation(attestParameterSpec.getKeyGenParameterSpec().getKeystoreAlias(), constructAttestationArguments(attestParameterSpec));
    }
}
