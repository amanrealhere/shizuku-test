package com.samsung.android.security.keystore;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes2.dex */
public final class AttestParameterSpec {
    private static final String DEFAULT_KEY_ALGORITHM = "EC";
    private final String mAlgorithm;
    private final X500Principal mCertificateSubject;
    private final byte[] mChallenge;
    private final boolean mDeviceAttestation;
    private final boolean mDevicePropertiesAttestationIncluded;
    private final String mExtendedKeyUsage;
    private final String mPackageName;
    private final boolean mSAKUidRequired;
    private final KeyGenParameterSpec mSpec;
    private final boolean mVerifiableIntegrity;

    public AttestParameterSpec(String str, byte[] bArr, boolean z9, boolean z11, boolean z12, boolean z13, String str2, String str3, KeyGenParameterSpec keyGenParameterSpec, X500Principal x500Principal) {
        if (TextUtils.isEmpty(str)) {
            this.mAlgorithm = DEFAULT_KEY_ALGORITHM;
        } else {
            this.mAlgorithm = str;
        }
        this.mChallenge = cloneIfNotNull(bArr);
        this.mDeviceAttestation = z9;
        this.mVerifiableIntegrity = z11;
        this.mDevicePropertiesAttestationIncluded = z12;
        this.mSAKUidRequired = z13;
        this.mExtendedKeyUsage = str2;
        this.mPackageName = str3;
        this.mSpec = keyGenParameterSpec;
        this.mCertificateSubject = x500Principal;
    }

    private byte[] cloneIfNotNull(byte[] bArr) {
        if (bArr != null) {
            return (byte[]) bArr.clone();
        }
        return null;
    }

    @NonNull
    public String getAlgorithm() {
        return this.mAlgorithm;
    }

    @NonNull
    public X500Principal getCertificateSubject() {
        return this.mCertificateSubject;
    }

    @NonNull
    public byte[] getChallenge() {
        return this.mChallenge;
    }

    public String getExtendedKeyUsage() {
        return this.mExtendedKeyUsage;
    }

    @NonNull
    public KeyGenParameterSpec getKeyGenParameterSpec() {
        return this.mSpec;
    }

    @Nullable
    public String getPackageName() {
        return this.mPackageName;
    }

    @NonNull
    public boolean isDeviceAttestation() {
        return this.mDeviceAttestation;
    }

    public boolean isDevicePropertiesAttestationIncluded() {
        return this.mDevicePropertiesAttestationIncluded;
    }

    public boolean isSAKUidRequired() {
        return this.mSAKUidRequired;
    }

    @NonNull
    public boolean isVerifiableIntegrity() {
        return this.mVerifiableIntegrity;
    }

    public AttestParameterSpec(String str, byte[] bArr, boolean z9, boolean z11, String str2, KeyGenParameterSpec keyGenParameterSpec, X500Principal x500Principal) {
        this(str, bArr, z9, z11, false, false, null, str2, keyGenParameterSpec, x500Principal);
    }

    public static final class Builder {
        private String mAlgorithm;
        private X500Principal mCertificateSubject;
        private final byte[] mChallenge;
        private boolean mDeviceAttestation;
        private boolean mDevicePropertiesAttestationIncluded;
        private String mExtendedKeyUsage;
        private String mPackageName;
        private boolean mSAKUidRequired;
        private KeyGenParameterSpec mSpec;
        private boolean mVerifiableIntegrity;

        public Builder(@NonNull String str, @NonNull byte[] bArr) {
            this.mAlgorithm = AttestParameterSpec.DEFAULT_KEY_ALGORITHM;
            this.mDeviceAttestation = false;
            this.mVerifiableIntegrity = false;
            this.mDevicePropertiesAttestationIncluded = false;
            this.mSAKUidRequired = false;
            this.mExtendedKeyUsage = null;
            this.mPackageName = null;
            this.mCertificateSubject = null;
            if (str == null) {
                throw new NullPointerException("alias == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("alias must not be empty");
            }
            if (bArr == null) {
                throw new NullPointerException("challenge == null");
            }
            this.mSpec = new KeyGenParameterSpec.Builder(str, 4).setDigests("NONE", "SHA-1", "SHA-224", AttestationUtils.PUBKEY_DIGEST_ALGORITHM, "SHA-384", "SHA-512").build();
            this.mChallenge = bArr;
        }

        @NonNull
        public AttestParameterSpec build() {
            return new AttestParameterSpec(this.mAlgorithm, this.mChallenge, this.mDeviceAttestation, this.mVerifiableIntegrity, this.mDevicePropertiesAttestationIncluded, this.mSAKUidRequired, this.mExtendedKeyUsage, this.mPackageName, this.mSpec, this.mCertificateSubject);
        }

        @NonNull
        public Builder setAlgorithm(String str) {
            this.mAlgorithm = str;
            return this;
        }

        @NonNull
        public Builder setCertificateSubject(@NonNull X500Principal x500Principal) {
            this.mCertificateSubject = x500Principal;
            return this;
        }

        @NonNull
        public Builder setDeviceAttestation(boolean z9) {
            this.mDeviceAttestation = z9;
            return this;
        }

        @NonNull
        public Builder setDevicePropertiesAttestationIncluded(boolean z9) {
            this.mDevicePropertiesAttestationIncluded = z9;
            return this;
        }

        @NonNull
        public Builder setExtendedKeyUsage(String str) {
            this.mExtendedKeyUsage = SAKAttestProperties.convertEKUStringToOID(str);
            return this;
        }

        @NonNull
        public Builder setKeyGenParameterSpec(KeyGenParameterSpec keyGenParameterSpec) {
            this.mSpec = keyGenParameterSpec;
            return this;
        }

        @NonNull
        public Builder setPackageName(String str) {
            this.mPackageName = str;
            return this;
        }

        @NonNull
        public Builder setSAKUidRequired(boolean z9) {
            this.mSAKUidRequired = z9;
            return this;
        }

        @NonNull
        public Builder setVerifiableIntegrity(boolean z9) {
            this.mVerifiableIntegrity = z9;
            return this;
        }

        public Builder(@NonNull AttestParameterSpec attestParameterSpec) {
            this(attestParameterSpec.getKeyGenParameterSpec().getKeystoreAlias(), attestParameterSpec.getChallenge());
            this.mAlgorithm = attestParameterSpec.getAlgorithm();
            this.mDeviceAttestation = attestParameterSpec.isDeviceAttestation();
            this.mVerifiableIntegrity = attestParameterSpec.isVerifiableIntegrity();
            this.mDevicePropertiesAttestationIncluded = attestParameterSpec.isDevicePropertiesAttestationIncluded();
            this.mSAKUidRequired = attestParameterSpec.isSAKUidRequired();
            this.mPackageName = attestParameterSpec.getPackageName();
            this.mSpec = attestParameterSpec.getKeyGenParameterSpec();
            this.mCertificateSubject = attestParameterSpec.getCertificateSubject();
        }
    }
}
