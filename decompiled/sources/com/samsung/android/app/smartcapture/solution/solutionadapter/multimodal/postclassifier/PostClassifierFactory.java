package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier;

import com.samsung.android.app.smartcapture.solution.model.Classification;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/postclassifier/PostClassifierFactory;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PostClassifierFactory {

    /* JADX INFO: renamed from: a */
    public static final PostClassifierFactory f17518a = new PostClassifierFactory();

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17519a;

        static {
            int[] iArr = new int[Classification.values().length];
            try {
                iArr[Classification.COUPON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Classification.BOARDING_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Classification.PLACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Classification.MEDIA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Classification.EVENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Classification.SHOPPING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Classification.TRANSPORT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Classification.MEMBERSHIP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Classification.RESERVATION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f17519a = iArr;
        }
    }

    private PostClassifierFactory() {
    }
}
