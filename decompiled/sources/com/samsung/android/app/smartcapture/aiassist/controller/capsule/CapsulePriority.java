package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.AiAssistCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleType;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b&\b\u0086\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/CapsulePriority;", "", "Companion", "TRANSLATE", "SAVE_A_STICKER", "WALLET_COUPON", "WALLET_BOARDING_PASS", "WALLET_MEMBERSHIP", "QR", "MULTIMODAL_MUSIC", "TABLE", "MULTIMODAL", "ENTITY_ADD_EVENT", "ENTITY_CALL", "ENTITY_BANK_ACCOUNT_NUMBER", "ENTITY_MAP", "ENTITY_EMAIL", "ENTITY_WEBSITE", "ENTITY_VIEW_EVENT", "ENTITY_CONVERT_UNIT", "EXTERNAL_SEARCH_BIXBY", "EDIT", "AI_GENERATE_PORTRAIT", "WRITING_ASSIST", "DRAWING_ASSIST", "CREATIVE_STUDIO", "AI_DRAWING", "AI_GENERATE_EDITOR", "DECORATE_PHONE", "ENTITY_ADD_TO_REMINDER", "ENTITY_SEND_MESSAGE", "ENTITY_ADD_CONTACT", "CREATE_GIF_BASIC", "DEFAULT", "IN_MORE_BUTTON", "ADD_TO_NOTE", "POPUP", "TOOLBAR", "INVALID", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapsulePriority {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CapsulePriority[] $VALUES;
    public static final CapsulePriority ADD_TO_NOTE;
    public static final CapsulePriority AI_DRAWING;
    public static final CapsulePriority AI_GENERATE_EDITOR;
    public static final CapsulePriority AI_GENERATE_PORTRAIT;
    public static final CapsulePriority CREATE_GIF_BASIC;
    public static final CapsulePriority CREATIVE_STUDIO;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final CapsulePriority DECORATE_PHONE;
    public static final CapsulePriority DEFAULT;
    public static final CapsulePriority DRAWING_ASSIST;
    public static final CapsulePriority EDIT;
    public static final CapsulePriority ENTITY_ADD_CONTACT;
    public static final CapsulePriority ENTITY_ADD_EVENT;
    public static final CapsulePriority ENTITY_ADD_TO_REMINDER;
    public static final CapsulePriority ENTITY_BANK_ACCOUNT_NUMBER;
    public static final CapsulePriority ENTITY_CALL;
    public static final CapsulePriority ENTITY_CONVERT_UNIT;
    public static final CapsulePriority ENTITY_EMAIL;
    public static final CapsulePriority ENTITY_MAP;
    public static final CapsulePriority ENTITY_SEND_MESSAGE;
    public static final CapsulePriority ENTITY_VIEW_EVENT;
    public static final CapsulePriority ENTITY_WEBSITE;
    public static final CapsulePriority EXTERNAL_SEARCH_BIXBY;
    public static final CapsulePriority INVALID;
    public static final CapsulePriority IN_MORE_BUTTON;
    public static final CapsulePriority MULTIMODAL;
    public static final CapsulePriority MULTIMODAL_MUSIC;
    public static final CapsulePriority POPUP;

    /* JADX INFO: renamed from: QR */
    public static final CapsulePriority f10806QR;
    public static final CapsulePriority SAVE_A_STICKER;
    public static final CapsulePriority TABLE;
    public static final CapsulePriority TOOLBAR;
    public static final CapsulePriority TRANSLATE;
    public static final CapsulePriority WALLET_BOARDING_PASS;
    public static final CapsulePriority WALLET_COUPON;
    public static final CapsulePriority WALLET_MEMBERSHIP;
    public static final CapsulePriority WRITING_ASSIST;
    private static final Logger log;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/CapsulePriority$Companion;", "", "<init>", "()V", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "log", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f10807a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f10808b;

            /* JADX INFO: renamed from: c */
            public static final /* synthetic */ int[] f10809c;

            static {
                int[] iArr = new int[ActionType.values().length];
                try {
                    iArr[ActionType.TRANSLATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ActionType.ADD_TO_NOTE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ActionType.WALLET_COUPON.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ActionType.WALLET_BOARDING_PASS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ActionType.WALLET_MEMBERSHIP.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ActionType.ENTITY_WEBSITE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[ActionType.ENTITY_CALL.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[ActionType.ENTITY_SEND_MESSAGE.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[ActionType.ENTITY_ADD_CONTACT.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[ActionType.ENTITY_ADD_REMINDER.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[ActionType.MULTIMODAL_ADD_REMINDER.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[ActionType.ENTITY_EMAIL.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[ActionType.ENTITY_ADD_EVENT.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[ActionType.MULTIMODAL_ADD_EVENT.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[ActionType.ENTITY_VIEW_EVENT.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[ActionType.ENTITY_CONVERT_UNIT.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[ActionType.ENTITY_MAP.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[ActionType.ENTITY_BANK_ACCOUNT_NUMBER.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[ActionType.MULTIMODAL_MUSIC.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[ActionType.OTHER.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                f10807a = iArr;
                int[] iArr2 = new int[CapsuleType.values().length];
                try {
                    iArr2[CapsuleType.EXTERNAL_SEARCH_BIXBY.ordinal()] = 1;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr2[CapsuleType.AI_ASSIST.ordinal()] = 2;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr2[CapsuleType.STICKER.ordinal()] = 3;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr2[CapsuleType.f12028QR.ordinal()] = 4;
                } catch (NoSuchFieldError unused24) {
                }
                try {
                    iArr2[CapsuleType.SCREEN_CATEGORY.ordinal()] = 5;
                } catch (NoSuchFieldError unused25) {
                }
                try {
                    iArr2[CapsuleType.TOOLBAR.ordinal()] = 6;
                } catch (NoSuchFieldError unused26) {
                }
                try {
                    iArr2[CapsuleType.TRANSLATE.ordinal()] = 7;
                } catch (NoSuchFieldError unused27) {
                }
                try {
                    iArr2[CapsuleType.POPUP.ordinal()] = 8;
                } catch (NoSuchFieldError unused28) {
                }
                try {
                    iArr2[CapsuleType.EDIT.ordinal()] = 9;
                } catch (NoSuchFieldError unused29) {
                }
                try {
                    iArr2[CapsuleType.GIF.ordinal()] = 10;
                } catch (NoSuchFieldError unused30) {
                }
                try {
                    iArr2[CapsuleType.WRITING_ASSIST.ordinal()] = 11;
                } catch (NoSuchFieldError unused31) {
                }
                try {
                    iArr2[CapsuleType.SET_AS_WALLPAPER.ordinal()] = 12;
                } catch (NoSuchFieldError unused32) {
                }
                try {
                    iArr2[CapsuleType.TABLE.ordinal()] = 13;
                } catch (NoSuchFieldError unused33) {
                }
                f10808b = iArr2;
                int[] iArr3 = new int[CapsuleAction.values().length];
                try {
                    iArr3[CapsuleAction.GENERATIVE_EDIT.ordinal()] = 1;
                } catch (NoSuchFieldError unused34) {
                }
                try {
                    iArr3[CapsuleAction.DRAWING_ASSIST.ordinal()] = 2;
                } catch (NoSuchFieldError unused35) {
                }
                try {
                    iArr3[CapsuleAction.CREATIVE_STUDIO.ordinal()] = 3;
                } catch (NoSuchFieldError unused36) {
                }
                try {
                    iArr3[CapsuleAction.SKETCH_TO_IMAGE.ordinal()] = 4;
                } catch (NoSuchFieldError unused37) {
                }
                f10809c = iArr3;
            }
        }

        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static CapsulePriority m5686a(Capsule capsule) {
            AbstractC6405j.m14278f(capsule, "capsule");
            switch (WhenMappings.f10807a[capsule.getF12050f().ordinal()]) {
                case 1:
                    return CapsulePriority.TRANSLATE;
                case 2:
                    return CapsulePriority.ADD_TO_NOTE;
                case 3:
                    return CapsulePriority.WALLET_COUPON;
                case 4:
                    return CapsulePriority.WALLET_BOARDING_PASS;
                case 5:
                    return CapsulePriority.WALLET_MEMBERSHIP;
                case 6:
                    return CapsulePriority.ENTITY_WEBSITE;
                case 7:
                    return CapsulePriority.ENTITY_CALL;
                case 8:
                    return CapsulePriority.ENTITY_SEND_MESSAGE;
                case 9:
                    return CapsulePriority.ENTITY_ADD_CONTACT;
                case 10:
                case 11:
                    return CapsulePriority.ENTITY_ADD_TO_REMINDER;
                case 12:
                    return CapsulePriority.ENTITY_EMAIL;
                case 13:
                    return CapsulePriority.ENTITY_ADD_EVENT;
                case 14:
                    Rune.f13043a.getClass();
                    return Rune.m6384c() ? CapsulePriority.ENTITY_ADD_EVENT : CapsulePriority.MULTIMODAL;
                case 15:
                    return CapsulePriority.ENTITY_VIEW_EVENT;
                case 16:
                    return CapsulePriority.ENTITY_CONVERT_UNIT;
                case 17:
                    return CapsulePriority.ENTITY_MAP;
                case 18:
                    return CapsulePriority.ENTITY_BANK_ACCOUNT_NUMBER;
                case 19:
                    return CapsulePriority.MULTIMODAL_MUSIC;
                case 20:
                    switch (WhenMappings.f10808b[capsule.getF12020f().ordinal()]) {
                        case 1:
                            return CapsulePriority.EXTERNAL_SEARCH_BIXBY;
                        case 2:
                            if (!(capsule instanceof AiAssistCapsule)) {
                                return CapsulePriority.DEFAULT;
                            }
                            int i11 = WhenMappings.f10809c[((AiAssistCapsule) capsule).f12016g.ordinal()];
                            if (i11 == 1) {
                                return CapsulePriority.AI_GENERATE_EDITOR;
                            }
                            if (i11 == 2) {
                                return CapsulePriority.DRAWING_ASSIST;
                            }
                            if (i11 != 3) {
                                return i11 != 4 ? CapsulePriority.AI_GENERATE_PORTRAIT : CapsulePriority.AI_DRAWING;
                            }
                            return CapsulePriority.CREATIVE_STUDIO;
                        case 3:
                            return CapsulePriority.SAVE_A_STICKER;
                        case 4:
                            return CapsulePriority.f10806QR;
                        case 5:
                            return CapsulePriority.MULTIMODAL;
                        case 6:
                            return CapsulePriority.TOOLBAR;
                        case 7:
                            return CapsulePriority.TRANSLATE;
                        case 8:
                            return CapsulePriority.POPUP;
                        case 9:
                            return CapsulePriority.EDIT;
                        case 10:
                            return CapsulePriority.CREATE_GIF_BASIC;
                        case 11:
                            return CapsulePriority.WRITING_ASSIST;
                        case 12:
                            return CapsulePriority.DECORATE_PHONE;
                        case 13:
                            return CapsulePriority.TABLE;
                        default:
                            return CapsulePriority.DEFAULT;
                    }
                default:
                    CapsulePriority.log.mo6509a(AbstractC2834b.m8492i("cannot found any capsule priority : ", capsule.getF12014e()), new Object[0]);
                    return CapsulePriority.INVALID;
            }
        }

        private Companion() {
        }
    }

    static {
        CapsulePriority capsulePriority = new CapsulePriority("TRANSLATE", 0);
        TRANSLATE = capsulePriority;
        CapsulePriority capsulePriority2 = new CapsulePriority("SAVE_A_STICKER", 1);
        SAVE_A_STICKER = capsulePriority2;
        CapsulePriority capsulePriority3 = new CapsulePriority("WALLET_COUPON", 2);
        WALLET_COUPON = capsulePriority3;
        CapsulePriority capsulePriority4 = new CapsulePriority("WALLET_BOARDING_PASS", 3);
        WALLET_BOARDING_PASS = capsulePriority4;
        CapsulePriority capsulePriority5 = new CapsulePriority("WALLET_MEMBERSHIP", 4);
        WALLET_MEMBERSHIP = capsulePriority5;
        CapsulePriority capsulePriority6 = new CapsulePriority("QR", 5);
        f10806QR = capsulePriority6;
        CapsulePriority capsulePriority7 = new CapsulePriority("MULTIMODAL_MUSIC", 6);
        MULTIMODAL_MUSIC = capsulePriority7;
        CapsulePriority capsulePriority8 = new CapsulePriority("TABLE", 7);
        TABLE = capsulePriority8;
        CapsulePriority capsulePriority9 = new CapsulePriority("MULTIMODAL", 8);
        MULTIMODAL = capsulePriority9;
        CapsulePriority capsulePriority10 = new CapsulePriority("ENTITY_ADD_EVENT", 9);
        ENTITY_ADD_EVENT = capsulePriority10;
        CapsulePriority capsulePriority11 = new CapsulePriority("ENTITY_CALL", 10);
        ENTITY_CALL = capsulePriority11;
        CapsulePriority capsulePriority12 = new CapsulePriority("ENTITY_BANK_ACCOUNT_NUMBER", 11);
        ENTITY_BANK_ACCOUNT_NUMBER = capsulePriority12;
        CapsulePriority capsulePriority13 = new CapsulePriority("ENTITY_MAP", 12);
        ENTITY_MAP = capsulePriority13;
        CapsulePriority capsulePriority14 = new CapsulePriority("ENTITY_EMAIL", 13);
        ENTITY_EMAIL = capsulePriority14;
        CapsulePriority capsulePriority15 = new CapsulePriority("ENTITY_WEBSITE", 14);
        ENTITY_WEBSITE = capsulePriority15;
        CapsulePriority capsulePriority16 = new CapsulePriority("ENTITY_VIEW_EVENT", 15);
        ENTITY_VIEW_EVENT = capsulePriority16;
        CapsulePriority capsulePriority17 = new CapsulePriority("ENTITY_CONVERT_UNIT", 16);
        ENTITY_CONVERT_UNIT = capsulePriority17;
        CapsulePriority capsulePriority18 = new CapsulePriority("EXTERNAL_SEARCH_BIXBY", 17);
        EXTERNAL_SEARCH_BIXBY = capsulePriority18;
        CapsulePriority capsulePriority19 = new CapsulePriority("EDIT", 18);
        EDIT = capsulePriority19;
        CapsulePriority capsulePriority20 = new CapsulePriority("AI_GENERATE_PORTRAIT", 19);
        AI_GENERATE_PORTRAIT = capsulePriority20;
        CapsulePriority capsulePriority21 = new CapsulePriority("WRITING_ASSIST", 20);
        WRITING_ASSIST = capsulePriority21;
        CapsulePriority capsulePriority22 = new CapsulePriority("DRAWING_ASSIST", 21);
        DRAWING_ASSIST = capsulePriority22;
        CapsulePriority capsulePriority23 = new CapsulePriority("CREATIVE_STUDIO", 22);
        CREATIVE_STUDIO = capsulePriority23;
        CapsulePriority capsulePriority24 = new CapsulePriority("AI_DRAWING", 23);
        AI_DRAWING = capsulePriority24;
        CapsulePriority capsulePriority25 = new CapsulePriority("AI_GENERATE_EDITOR", 24);
        AI_GENERATE_EDITOR = capsulePriority25;
        CapsulePriority capsulePriority26 = new CapsulePriority("DECORATE_PHONE", 25);
        DECORATE_PHONE = capsulePriority26;
        CapsulePriority capsulePriority27 = new CapsulePriority("ENTITY_ADD_TO_REMINDER", 26);
        ENTITY_ADD_TO_REMINDER = capsulePriority27;
        CapsulePriority capsulePriority28 = new CapsulePriority("ENTITY_SEND_MESSAGE", 27);
        ENTITY_SEND_MESSAGE = capsulePriority28;
        CapsulePriority capsulePriority29 = new CapsulePriority("ENTITY_ADD_CONTACT", 28);
        ENTITY_ADD_CONTACT = capsulePriority29;
        CapsulePriority capsulePriority30 = new CapsulePriority("CREATE_GIF_BASIC", 29);
        CREATE_GIF_BASIC = capsulePriority30;
        CapsulePriority capsulePriority31 = new CapsulePriority("DEFAULT", 30);
        DEFAULT = capsulePriority31;
        CapsulePriority capsulePriority32 = new CapsulePriority("IN_MORE_BUTTON", 31);
        IN_MORE_BUTTON = capsulePriority32;
        CapsulePriority capsulePriority33 = new CapsulePriority("ADD_TO_NOTE", 32);
        ADD_TO_NOTE = capsulePriority33;
        CapsulePriority capsulePriority34 = new CapsulePriority("POPUP", 33);
        POPUP = capsulePriority34;
        CapsulePriority capsulePriority35 = new CapsulePriority("TOOLBAR", 34);
        TOOLBAR = capsulePriority35;
        CapsulePriority capsulePriority36 = new CapsulePriority("INVALID", 35);
        INVALID = capsulePriority36;
        CapsulePriority[] capsulePriorityArr = {capsulePriority, capsulePriority2, capsulePriority3, capsulePriority4, capsulePriority5, capsulePriority6, capsulePriority7, capsulePriority8, capsulePriority9, capsulePriority10, capsulePriority11, capsulePriority12, capsulePriority13, capsulePriority14, capsulePriority15, capsulePriority16, capsulePriority17, capsulePriority18, capsulePriority19, capsulePriority20, capsulePriority21, capsulePriority22, capsulePriority23, capsulePriority24, capsulePriority25, capsulePriority26, capsulePriority27, capsulePriority28, capsulePriority29, capsulePriority30, capsulePriority31, capsulePriority32, capsulePriority33, capsulePriority34, capsulePriority35, capsulePriority36};
        $VALUES = capsulePriorityArr;
        $ENTRIES = AbstractC11664aa.m20951a(capsulePriorityArr);
        INSTANCE = new Companion(0);
        Logger.f13199a.getClass();
        log = Logger.Companion.m6513b("CapsulePriority");
    }

    public static CapsulePriority valueOf(String str) {
        return (CapsulePriority) Enum.valueOf(CapsulePriority.class, str);
    }

    public static CapsulePriority[] values() {
        return (CapsulePriority[]) $VALUES.clone();
    }
}
