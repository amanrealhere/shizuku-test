package com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper;

import com.samsung.android.sdk.ocr.OCRLanguage;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u000b\u001a\u00020\fH ¢\u0006\u0002\b\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/ocrwrapper/TextExtractionOCRLanguage;", "", "id", "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "All", "English", "Korean", "getConvertedId", "Lcom/samsung/android/sdk/ocr/OCRLanguage;", "getConvertedId$deepsky_sdk_textextraction_9_5_40_release", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public enum TextExtractionOCRLanguage {
    All { // from class: com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.TextExtractionOCRLanguage.All
        @Override // com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.TextExtractionOCRLanguage
        public OCRLanguage getConvertedId$deepsky_sdk_textextraction_9_5_40_release() {
            return OCRLanguage.AUTO;
        }
    },
    English { // from class: com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.TextExtractionOCRLanguage.English
        @Override // com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.TextExtractionOCRLanguage
        public OCRLanguage getConvertedId$deepsky_sdk_textextraction_9_5_40_release() {
            return OCRLanguage.ENGLISH;
        }
    },
    Korean { // from class: com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.TextExtractionOCRLanguage.Korean
        @Override // com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.TextExtractionOCRLanguage
        public OCRLanguage getConvertedId$deepsky_sdk_textextraction_9_5_40_release() {
            return OCRLanguage.KOREAN;
        }
    };

    private final int id;
    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/ocrwrapper/TextExtractionOCRLanguage$Companion;", "", "<init>", "()V", "getByValue", "Lcom/samsung/android/app/sdk/deepsky/textextraction/ocrwrapper/TextExtractionOCRLanguage;", "value", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017  */
        /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
        public final TextExtractionOCRLanguage getByValue(int value) {
            for (TextExtractionOCRLanguage textExtractionOCRLanguage : TextExtractionOCRLanguage.values()) {
                if (textExtractionOCRLanguage.getId() == value) {
                    if (textExtractionOCRLanguage == null) {
                        return TextExtractionOCRLanguage.All;
                    }
                    return textExtractionOCRLanguage;
                }
            }
            textExtractionOCRLanguage = null;
            if (textExtractionOCRLanguage == null) {
                return TextExtractionOCRLanguage.All;
            }
            return textExtractionOCRLanguage;
        }

        private Companion() {
        }
    }

    /* synthetic */ TextExtractionOCRLanguage(int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11);
    }

    public abstract OCRLanguage getConvertedId$deepsky_sdk_textextraction_9_5_40_release();

    public final int getId() {
        return this.id;
    }

    TextExtractionOCRLanguage(int i11) {
        this.id = i11;
    }
}
