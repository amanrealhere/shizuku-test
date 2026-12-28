package com.samsung.android.app.smartcapture.aiassist.model.capsule;

import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, m14256d2 = {"aiassist_aiRelease"}, m14257k = 2, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class ActionTypeKt {

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12013a;

        static {
            int[] iArr = new int[CapsuleActionType.values().length];
            try {
                iArr[CapsuleActionType.ENTITY_CALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CapsuleActionType.ENTITY_SEND_MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CapsuleActionType.ENTITY_ADD_CONTACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CapsuleActionType.ENTITY_WEBSITE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CapsuleActionType.ENTITY_EMAIL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CapsuleActionType.ENTITY_ADD_EVENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CapsuleActionType.ENTITY_ADD_REMINDER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CapsuleActionType.ENTITY_CONVERT_UNIT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CapsuleActionType.ENTITY_MAP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[CapsuleActionType.ENTITY_BANK_ACCOUNT_NUMBER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[CapsuleActionType.ENTITY_VIEW_EVENT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[CapsuleActionType.WALLET_COUPON.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[CapsuleActionType.WALLET_BOARDING_PASS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[CapsuleActionType.WALLET_MEMBERSHIP.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[CapsuleActionType.TRANSLATE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[CapsuleActionType.ADD_TO_NOTE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[CapsuleActionType.COPY_ALL.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            f12013a = iArr;
            int[] iArr2 = new int[ActionType.values().length];
            try {
                iArr2[ActionType.ENTITY_CALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[ActionType.ENTITY_SEND_MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[ActionType.ENTITY_ADD_CONTACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[ActionType.ENTITY_WEBSITE.ordinal()] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[ActionType.ENTITY_EMAIL.ordinal()] = 5;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[ActionType.ENTITY_ADD_EVENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[ActionType.ENTITY_ADD_REMINDER.ordinal()] = 7;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[ActionType.ENTITY_CONVERT_UNIT.ordinal()] = 8;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[ActionType.ENTITY_MAP.ordinal()] = 9;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[ActionType.ENTITY_BANK_ACCOUNT_NUMBER.ordinal()] = 10;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[ActionType.ENTITY_VIEW_EVENT.ordinal()] = 11;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr2[ActionType.WALLET_COUPON.ordinal()] = 12;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr2[ActionType.WALLET_BOARDING_PASS.ordinal()] = 13;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr2[ActionType.WALLET_MEMBERSHIP.ordinal()] = 14;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr2[ActionType.TRANSLATE.ordinal()] = 15;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr2[ActionType.ADD_TO_NOTE.ordinal()] = 16;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr2[ActionType.COPY_ALL.ordinal()] = 17;
            } catch (NoSuchFieldError unused34) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final ActionType m5983a(String str) {
        AbstractC6405j.m14278f(str, "<this>");
        int iHashCode = str.hashCode();
        if (iHashCode == 653222902) {
            if (str.equals("Membership")) {
                return ActionType.WALLET_MEMBERSHIP;
            }
            return null;
        }
        if (iHashCode == 691810669) {
            if (str.equals("Boardingpass")) {
                return ActionType.WALLET_BOARDING_PASS;
            }
            return null;
        }
        if (iHashCode == 2024260678 && str.equals("Coupon")) {
            return ActionType.WALLET_COUPON;
        }
        return null;
    }
}
