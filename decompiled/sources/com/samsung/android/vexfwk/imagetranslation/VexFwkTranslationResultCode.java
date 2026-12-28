package com.samsung.android.vexfwk.imagetranslation;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/imagetranslation/VexFwkTranslationResultCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "SUCCESS", "INVALID_DIRECTION", "LANGUAGE_PACK_REQUIRED", "RENDERING_FAILURE", "OCR_EMPTY", "TRANSLATION_EMPTY", "TEXT_TRANSLATOR_SAFETY_FILTER_ERROR", "TEXT_TRANSLATOR_SAFETY_FILTER_NETWORK_ERROR", "TEXT_TRANSLATOR_SAFETY_FILTER_SA_TOKEN_ERROR", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public enum VexFwkTranslationResultCode {
    SUCCESS(0),
    INVALID_DIRECTION(1),
    LANGUAGE_PACK_REQUIRED(2),
    RENDERING_FAILURE(3),
    OCR_EMPTY(4),
    TRANSLATION_EMPTY(5),
    TEXT_TRANSLATOR_SAFETY_FILTER_ERROR(6),
    TEXT_TRANSLATOR_SAFETY_FILTER_NETWORK_ERROR(7),
    TEXT_TRANSLATOR_SAFETY_FILTER_SA_TOKEN_ERROR(8);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/imagetranslation/VexFwkTranslationResultCode$Companion;", "", "<init>", "()V", "fromInt", "Lcom/samsung/android/vexfwk/imagetranslation/VexFwkTranslationResultCode;", "value", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VexFwkTranslationResultCode fromInt(int value) {
            for (VexFwkTranslationResultCode vexFwkTranslationResultCode : VexFwkTranslationResultCode.getEntries()) {
                if (vexFwkTranslationResultCode.getValue() == value) {
                    return vexFwkTranslationResultCode;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        private Companion() {
        }
    }

    VexFwkTranslationResultCode(int i11) {
        this.value = i11;
    }

    public static final VexFwkTranslationResultCode fromInt(int i11) {
        return INSTANCE.fromInt(i11);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
