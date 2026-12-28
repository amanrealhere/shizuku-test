package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import androidx.annotation.Keep;
import androidx.fragment.app.C0436e0;
import androidx.room.C0624a0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p077ct.C3552m;
import p534wx.AbstractC11564l;
import p534wx.C11569q;
import p545x9.AbstractC11664aa;
import p566xx.C12163m;
import p566xx.InterfaceC12160j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b;\b\u0086\u0081\u0002\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001=B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<¨\u0006>"}, m14256d2 = {"Lcom/samsung/android/sdk/scs/ai/visual/c2pa/C2paError;", "", "errString", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getErrString", "()Ljava/lang/String;", "NO_C2PA_MANIFEST", "CLAIM_MISSING", "CLAIM_MULTIPLE", "HARD_BINDINGS_MISSING", "CLAIM_REQUIRED_MISSING", "CLAIM_CBOR_INVALID", "INGREDIENT_HASHEDURI_MISMATCH", "CLAIM_SIGNATURE_MISSING", "CLAIM_SIGNATURE_MISMATCH", "MANIFEST_INACCESSIBLE", "MANIFEST_MULTIPLE_PARENTS", "MANIFEST_UPDATE_INVALID", "MANIFEST_UPDATE_WRONG_PARENTS", "SIGNING_CREDENTIAL_UNTRUSTED", "SIGNING_CREDENTIAL_INVALID", "SIGNING_CREDENTIAL_REVOKED", "SIGNING_CREDENTIAL_EXPIRED", "TIMESTAMP_MISMATCH", "TIMESTAMP_UNTRUSTED", "TIMESTAMP_OUTSIDE_VALIDITY", "ASSERTION_HASHEDURI_MISMATCH", "ASSERTION_MISSING", "ASSERTION_UNDECLARED", "ASSERTION_INACCESSIBLE", "ASSERTION_NOT_REDACTED", "ASSERTION_SELF_REDACTED", "ASSERTION_REQUIRED_MISSING", "ASSERTION_JSON_INVALID", "ASSERTION_CBOR_INVALID", "ACTION_ASSERTION_INGREDIENT_MISMATCH", "ACTION_ASSERTION_REDACTED", "ASSERTION_DATAHASH_MISMATCH", "ASSERTION_BMFFHASH_MISMATCH", "ASSERTION_BOXHASH_MISMATCH", "ASSERTION_BOXHASH_UNKNOWN", "ASSERTION_CLOUD_DATA_HARD_BINDING", "ASSERTION_CLOUD_DATA_ACTIONS", "ALGORITHM_UNSUPPORTED", "GENERAL_ERROR", "OLD_VERSION", "UNSUPPORTED_TYPE", "INVALID_CLAIM_SIGNATURE", "INVALID_PATH", "MANIFEST_PARSING_ERROR", "INVALID_SIGN_ALG", "C2PA_ERROR_UNKNOWN", "SERVICE_NOT_INITIALIZED", "INVALID_PARENT_PATH", "INVALID_INGREDIENT_PATH", "INTERNAL_SERVICE_ERROR", "PFD_READ_ERROR", "MISSING_CONFIG_ERROR", "TRUST_SET_ERROR", "Companion", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public enum C2paError {
    NO_C2PA_MANIFEST("no JUMBF data found"),
    CLAIM_MISSING("claim.missing"),
    CLAIM_MULTIPLE("claim.multiple"),
    HARD_BINDINGS_MISSING("claim.hardBindings.missing"),
    CLAIM_REQUIRED_MISSING("claim.required.missing"),
    CLAIM_CBOR_INVALID("claim.cbor.invalid"),
    INGREDIENT_HASHEDURI_MISMATCH("ingredient.hashedURI.mismatch"),
    CLAIM_SIGNATURE_MISSING("claimSignature.missing"),
    CLAIM_SIGNATURE_MISMATCH("claimSignature.mismatch"),
    MANIFEST_INACCESSIBLE("manifest.inaccessible"),
    MANIFEST_MULTIPLE_PARENTS("manifest.multipleParents"),
    MANIFEST_UPDATE_INVALID("manifest.update.invalid"),
    MANIFEST_UPDATE_WRONG_PARENTS("manifest.update.wrongParents"),
    SIGNING_CREDENTIAL_UNTRUSTED("signingCredential.untrusted"),
    SIGNING_CREDENTIAL_INVALID("signingCredential.invalid"),
    SIGNING_CREDENTIAL_REVOKED("signingCredential.revoked"),
    SIGNING_CREDENTIAL_EXPIRED("signingCredential.expired"),
    TIMESTAMP_MISMATCH("timeStamp.mismatch"),
    TIMESTAMP_UNTRUSTED("timeStamp.untrusted"),
    TIMESTAMP_OUTSIDE_VALIDITY("timeStamp.outsideValidity"),
    ASSERTION_HASHEDURI_MISMATCH("assertion.hashedURI.mismatch"),
    ASSERTION_MISSING("assertion.missing"),
    ASSERTION_UNDECLARED("assertion.undeclared"),
    ASSERTION_INACCESSIBLE("assertion.inaccessible"),
    ASSERTION_NOT_REDACTED("assertion.notRedacted"),
    ASSERTION_SELF_REDACTED("assertion.selfRedacted"),
    ASSERTION_REQUIRED_MISSING("assertion.required.missing"),
    ASSERTION_JSON_INVALID("assertion.json.invalid"),
    ASSERTION_CBOR_INVALID("assertion.cbor.invalid"),
    ACTION_ASSERTION_INGREDIENT_MISMATCH("assertion.action.ingredientMismatch"),
    ACTION_ASSERTION_REDACTED("assertion.action.redacted"),
    ASSERTION_DATAHASH_MISMATCH("assertion.dataHash.mismatch"),
    ASSERTION_BMFFHASH_MISMATCH("assertion.bmffHash.mismatch"),
    ASSERTION_BOXHASH_MISMATCH("assertion.boxesHash.mismatch"),
    ASSERTION_BOXHASH_UNKNOWN("::assertion.boxesHash."),
    ASSERTION_CLOUD_DATA_HARD_BINDING("assertion.cloud-data.hardBinding"),
    ASSERTION_CLOUD_DATA_ACTIONS("assertion.cloud-data.actions"),
    ALGORITHM_UNSUPPORTED("algorithm.unsupported"),
    GENERAL_ERROR("general.error"),
    OLD_VERSION("prerelease content detected"),
    UNSUPPORTED_TYPE("type is unsupported"),
    INVALID_CLAIM_SIGNATURE("claim signature"),
    INVALID_PATH("invalid path"),
    MANIFEST_PARSING_ERROR("ManifestParsingError"),
    INVALID_SIGN_ALG("InvalidSignAlg"),
    C2PA_ERROR_UNKNOWN("C2PAUnKnown"),
    SERVICE_NOT_INITIALIZED("ServiceNotInitialized"),
    INVALID_PARENT_PATH("ParentPathSetError"),
    INVALID_INGREDIENT_PATH("IngredietPathError"),
    INTERNAL_SERVICE_ERROR("InternalServiceError"),
    PFD_READ_ERROR("PfdReadError"),
    MISSING_CONFIG_ERROR("MissingConfigError"),
    TRUST_SET_ERROR("TrustSetError");

    private final String errString;
    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Keep
    @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0016\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/sdk/scs/ai/visual/c2pa/C2paError$Companion;", "", "<init>", "()V", "fromErrorString", "", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/C2paError;", "errString", "", "checkInvalidV1", "", "checkInvalidV2", "checkInvalid", "soVersion", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/C2paSoVersionInfo;", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[C2paSoVersionInfo.values().length];
                try {
                    iArr[C2paSoVersionInfo.V2.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[C2paSoVersionInfo.V1.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean checkInvalidV1(String errString) {
            int i11;
            int i12;
            int i13;
            int i14;
            List<C2paError> listFromErrorString = fromErrorString(errString);
            if (listFromErrorString == null || !listFromErrorString.isEmpty()) {
                Iterator<T> it = listFromErrorString.iterator();
                while (it.hasNext()) {
                    if (!AbstractC7329l.m15683Q(new C2paError[]{C2paError.CLAIM_SIGNATURE_MISMATCH, C2paError.SIGNING_CREDENTIAL_UNTRUSTED, C2paError.GENERAL_ERROR}).contains((C2paError) it.next())) {
                        return true;
                    }
                }
            }
            if (listFromErrorString.contains(C2paError.CLAIM_SIGNATURE_MISMATCH) && !listFromErrorString.contains(C2paError.SIGNING_CREDENTIAL_UNTRUSTED)) {
                return true;
            }
            if (listFromErrorString.isEmpty()) {
                i11 = 0;
            } else {
                Iterator<T> it2 = listFromErrorString.iterator();
                i11 = 0;
                while (it2.hasNext()) {
                    if (((C2paError) it2.next()) == C2paError.SIGNING_CREDENTIAL_UNTRUSTED && (i11 = i11 + 1) < 0) {
                        AbstractC7333p.m15784n();
                        throw null;
                    }
                }
            }
            if (listFromErrorString.isEmpty()) {
                i12 = 0;
            } else {
                Iterator<T> it3 = listFromErrorString.iterator();
                i12 = 0;
                while (it3.hasNext()) {
                    if (((C2paError) it3.next()) == C2paError.GENERAL_ERROR && (i12 = i12 + 1) < 0) {
                        AbstractC7333p.m15784n();
                        throw null;
                    }
                }
            }
            if (i11 != i12) {
                if (listFromErrorString.isEmpty()) {
                    i13 = 0;
                } else {
                    Iterator<T> it4 = listFromErrorString.iterator();
                    i13 = 0;
                    while (it4.hasNext()) {
                        if (((C2paError) it4.next()) == C2paError.SIGNING_CREDENTIAL_UNTRUSTED && (i13 = i13 + 1) < 0) {
                            AbstractC7333p.m15784n();
                            throw null;
                        }
                    }
                }
                if (listFromErrorString.isEmpty()) {
                    i14 = 0;
                } else {
                    Iterator<T> it5 = listFromErrorString.iterator();
                    i14 = 0;
                    while (it5.hasNext()) {
                        if (((C2paError) it5.next()) == C2paError.CLAIM_SIGNATURE_MISMATCH && (i14 = i14 + 1) < 0) {
                            AbstractC7333p.m15784n();
                            throw null;
                        }
                    }
                }
                if (i13 != i14) {
                    return true;
                }
            }
            return false;
        }

        private final boolean checkInvalidV2(String errString) {
            int i11;
            int i12;
            int i13;
            ArrayList<C2paError> arrayListM15766x0 = AbstractC7332o.m15766x0(fromErrorString(errString));
            if (!arrayListM15766x0.isEmpty()) {
                if (arrayListM15766x0.isEmpty()) {
                    i11 = 0;
                } else {
                    i11 = 0;
                    for (C2paError c2paError : arrayListM15766x0) {
                        if (c2paError != C2paError.SIGNING_CREDENTIAL_EXPIRED && c2paError != C2paError.SIGNING_CREDENTIAL_REVOKED && c2paError != C2paError.CLAIM_SIGNATURE_MISMATCH && (i11 = i11 + 1) < 0) {
                            AbstractC7333p.m15784n();
                            throw null;
                        }
                    }
                }
                if (i11 <= 0) {
                    if (arrayListM15766x0.isEmpty()) {
                        i12 = 0;
                    } else {
                        i12 = 0;
                        for (C2paError c2paError2 : arrayListM15766x0) {
                            if ((c2paError2 == C2paError.SIGNING_CREDENTIAL_EXPIRED || c2paError2 == C2paError.SIGNING_CREDENTIAL_REVOKED) && (i12 = i12 + 1) < 0) {
                                AbstractC7333p.m15784n();
                                throw null;
                            }
                        }
                    }
                    if (arrayListM15766x0.isEmpty()) {
                        i13 = 0;
                    } else {
                        Iterator it = arrayListM15766x0.iterator();
                        i13 = 0;
                        while (it.hasNext()) {
                            if ((((C2paError) it.next()) == C2paError.CLAIM_SIGNATURE_MISMATCH) && (i13 = i13 + 1) < 0) {
                                AbstractC7333p.m15784n();
                                throw null;
                            }
                        }
                    }
                    if (i12 <= 0 || i12 < i13) {
                    }
                }
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C2paError fromErrorString$lambda$0(C2paError c2paError, InterfaceC12160j it) {
            AbstractC6405j.m14278f(it, "it");
            return c2paError;
        }

        public final boolean checkInvalid(String errString, C2paSoVersionInfo soVersion) {
            AbstractC6405j.m14278f(errString, "errString");
            AbstractC6405j.m14278f(soVersion, "soVersion");
            int i11 = WhenMappings.$EnumSwitchMapping$0[soVersion.ordinal()];
            if (i11 == 1) {
                return checkInvalidV2(errString);
            }
            if (i11 == 2) {
                return checkInvalidV1(errString);
            }
            throw new C0436e0(7);
        }

        public final List<C2paError> fromErrorString(String errString) {
            AbstractC6405j.m14278f(errString, "errString");
            ArrayList arrayList = new ArrayList();
            for (C2paError c2paError : C2paError.getEntries()) {
                String literal = c2paError.getErrString();
                AbstractC6405j.m14278f(literal, "literal");
                String strQuote = Pattern.quote(literal);
                AbstractC6405j.m14277e(strQuote, "quote(...)");
                C11569q c11569qM20817j = AbstractC11564l.m20817j(C12163m.m21639c(new C12163m(strQuote), errString), new C0624a0(10, c2paError));
                ArrayList arrayList2 = new ArrayList();
                Iterator it = c11569qM20817j.iterator();
                while (true) {
                    C3552m c3552m = (C3552m) it;
                    if (c3552m.hasNext()) {
                        arrayList2.add(c3552m.next());
                    }
                }
                arrayList.addAll(arrayList2);
            }
            if (errString.length() > 0 && arrayList.isEmpty()) {
                arrayList.add(C2paError.C2PA_ERROR_UNKNOWN);
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    C2paError(String str) {
        this.errString = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getErrString() {
        return this.errString;
    }
}
