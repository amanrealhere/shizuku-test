package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/sdk/scs/ai/visual/c2pa/DigitalSourceType;", "", "uri", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getUri", "()Ljava/lang/String;", "DIGITAL_CAPTURE", "COMPUTATIONAL_CAPTURE", "NEGATIVE_FILM", "POSITIVE_FILM", "PRINT", "HUMAN_EDITS", "MINOR_HUMAN_EDITS", "COMPOSITE_CAPTURE", "COMPOSITE", "COMPOSITE_SYNTHETIC", "COMPOSITE_WITH_TRAINED_ALGORITHMIC_MEDIA", "TRAINED_ALGORITHMIC_MEDIA", "ALGORITHMIC_MEDIA", "ALGORITHMICALLY_ENHANCED", "DIGITAL_CREATION", "DIGITAL_ART", "DATA_DRIVEN_MEDIA", "SCREEN_CAPTURE", "VIRTUAL_RECORDING", "C2PA_TRAINED_ALGORITHMIC_MEDIA_OLD", "C2PA_TRAINED_ALGORITHMIC_MEDIA_NEW", "C2PA_EMPTY", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public enum DigitalSourceType {
    DIGITAL_CAPTURE("http://cv.iptc.org/newscodes/digitalsourcetype/digitalCapture"),
    COMPUTATIONAL_CAPTURE("http://cv.iptc.org/newscodes/digitalsourcetype/computationalCapture"),
    NEGATIVE_FILM("http://cv.iptc.org/newscodes/digitalsourcetype/negativeFilm"),
    POSITIVE_FILM("http://cv.iptc.org/newscodes/digitalsourcetype/positiveFilm"),
    PRINT("http://cv.iptc.org/newscodes/digitalsourcetype/print"),
    HUMAN_EDITS("http://cv.iptc.org/newscodes/digitalsourcetype/humanEdits"),
    MINOR_HUMAN_EDITS("http://cv.iptc.org/newscodes/digitalsourcetype/minorHumanEdits"),
    COMPOSITE_CAPTURE("http://cv.iptc.org/newscodes/digitalsourcetype/compositeCapture"),
    COMPOSITE("http://cv.iptc.org/newscodes/digitalsourcetype/composite"),
    COMPOSITE_SYNTHETIC("http://cv.iptc.org/newscodes/digitalsourcetype/compositeSynthetic"),
    COMPOSITE_WITH_TRAINED_ALGORITHMIC_MEDIA("http://cv.iptc.org/newscodes/digitalsourcetype/compositeWithTrainedAlgorithmicMedia"),
    TRAINED_ALGORITHMIC_MEDIA("http://cv.iptc.org/newscodes/digitalsourcetype/trainedAlgorithmicMedia"),
    ALGORITHMIC_MEDIA("http://cv.iptc.org/newscodes/digitalsourcetype/algorithmicMedia"),
    ALGORITHMICALLY_ENHANCED("http://cv.iptc.org/newscodes/digitalsourcetype/algorithmicallyEnhanced"),
    DIGITAL_CREATION("http://cv.iptc.org/newscodes/digitalsourcetype/digitalCreation"),
    DIGITAL_ART("http://cv.iptc.org/newscodes/digitalsourcetype/digitalArt"),
    DATA_DRIVEN_MEDIA("http://cv.iptc.org/newscodes/digitalsourcetype/dataDrivenMedia"),
    SCREEN_CAPTURE("http://cv.iptc.org/newscodes/digitalsourcetype/screenCapture"),
    VIRTUAL_RECORDING("http://cv.iptc.org/newscodes/digitalsourcetype/virtualRecording"),
    C2PA_TRAINED_ALGORITHMIC_MEDIA_OLD("c2pa.trainedAlgorithmicData"),
    C2PA_TRAINED_ALGORITHMIC_MEDIA_NEW("http://c2pa.org/digitalsourcetype/trainedAlgorithmicData"),
    C2PA_EMPTY("http://c2pa.org/digitalsourcetype/empty");

    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
    private final String uri;

    DigitalSourceType(String str) {
        this.uri = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getUri() {
        return this.uri;
    }
}
