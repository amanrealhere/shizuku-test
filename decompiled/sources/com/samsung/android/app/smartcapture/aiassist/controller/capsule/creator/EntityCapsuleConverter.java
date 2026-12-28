package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.TextClassificationWrapper;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p021ay.C0915p1;
import q00.AbstractC8471a;
import th.RunnableC9794b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/EntityCapsuleConverter;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class EntityCapsuleConverter {

    /* JADX INFO: renamed from: g */
    public static final Companion f10948g = new Companion(0);

    /* JADX INFO: renamed from: h */
    public static final LoggerBase f10949h;

    /* JADX INFO: renamed from: a */
    public final Context f10950a;

    /* JADX INFO: renamed from: b */
    public final ScreenAiViewModel f10951b;

    /* JADX INFO: renamed from: c */
    public final Function0 f10952c;

    /* JADX INFO: renamed from: d */
    public final RunnableC9794b f10953d;

    /* JADX INFO: renamed from: e */
    public final TextClassificationWrapper f10954e;

    /* JADX INFO: renamed from: f */
    public final AtomicReference f10955f;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/EntityCapsuleConverter$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "ACTION_ID_CREATE_EVENT", "ACTION_ID_CREATE_REMINDER", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "log", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f10956a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f10957b;

            static {
                int[] iArr = new int[EntityType.values().length];
                try {
                    iArr[EntityType.PHONE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EntityType.EMAIL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EntityType.URL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EntityType.DATE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EntityType.DATE_TIME.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EntityType.ADDRESS.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[EntityType.UNIT.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[EntityType.BANK_ACCOUNT_NUMBER.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                f10956a = iArr;
                int[] iArr2 = new int[CapsuleActionType.values().length];
                try {
                    iArr2[CapsuleActionType.ENTITY_CALL.ordinal()] = 1;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr2[CapsuleActionType.ENTITY_SEND_MESSAGE.ordinal()] = 2;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr2[CapsuleActionType.ENTITY_ADD_CONTACT.ordinal()] = 3;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr2[CapsuleActionType.ENTITY_WEBSITE.ordinal()] = 4;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr2[CapsuleActionType.ENTITY_EMAIL.ordinal()] = 5;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr2[CapsuleActionType.ENTITY_ADD_EVENT.ordinal()] = 6;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr2[CapsuleActionType.ENTITY_ADD_REMINDER.ordinal()] = 7;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr2[CapsuleActionType.ENTITY_CONVERT_UNIT.ordinal()] = 8;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr2[CapsuleActionType.ENTITY_MAP.ordinal()] = 9;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr2[CapsuleActionType.ENTITY_BANK_ACCOUNT_NUMBER.ordinal()] = 10;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr2[CapsuleActionType.ENTITY_VIEW_EVENT.ordinal()] = 11;
                } catch (NoSuchFieldError unused19) {
                }
                f10957b = iArr2;
            }
        }

        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static CapsuleActionType m5743a(EntityType entityType, String actionId) {
            AbstractC6405j.m14278f(entityType, "<this>");
            AbstractC6405j.m14278f(actionId, "actionId");
            EntityCapsuleConverter.f10949h.mo6511c("convertToCapsuleActionType, entityType: " + entityType + ", actionId: " + actionId, new Object[0]);
            switch (WhenMappings.f10956a[entityType.ordinal()]) {
                case 1:
                    int iHashCode = actionId.hashCode();
                    if (iHashCode != -2059753723) {
                        if (iHashCode != -1826210545) {
                            if (iHashCode == 181427200 && actionId.equals("actions.intent.CREATE_CALL")) {
                                return CapsuleActionType.ENTITY_CALL;
                            }
                        } else if (actionId.equals("actions.intent.CREATE_CONTACT_POINT")) {
                            return CapsuleActionType.ENTITY_ADD_CONTACT;
                        }
                    } else if (actionId.equals("actions.intent.CREATE_MESSAGE")) {
                        return CapsuleActionType.ENTITY_SEND_MESSAGE;
                    }
                    return CapsuleActionType.ENTITY_CALL;
                case 2:
                    return CapsuleActionType.ENTITY_EMAIL;
                case 3:
                    return CapsuleActionType.ENTITY_WEBSITE;
                case 4:
                case 5:
                    if (actionId.equals("sec.actions.intent.CREATE_EVENT")) {
                        return CapsuleActionType.ENTITY_ADD_EVENT;
                    }
                    return actionId.equals("sec.actions.intent.CREATE_REMINDER") ? CapsuleActionType.ENTITY_ADD_REMINDER : CapsuleActionType.ENTITY_VIEW_EVENT;
                case 6:
                    return CapsuleActionType.ENTITY_MAP;
                case 7:
                    return CapsuleActionType.ENTITY_CONVERT_UNIT;
                case 8:
                    return CapsuleActionType.ENTITY_BANK_ACCOUNT_NUMBER;
                default:
                    return CapsuleActionType.OTHER;
            }
        }

        /* JADX INFO: renamed from: b */
        public static String m5744b(CapsuleActionType capsuleActionType, Context context, String str) {
            Integer numValueOf;
            String string;
            AbstractC6405j.m14278f(capsuleActionType, "<this>");
            AbstractC6405j.m14278f(str, "default");
            switch (WhenMappings.f10957b[capsuleActionType.ordinal()]) {
                case 1:
                    numValueOf = Integer.valueOf(R.string.entity_capsule_title_call);
                    break;
                case 2:
                    numValueOf = Integer.valueOf(R.string.entity_capsule_title_send_message);
                    break;
                case 3:
                    numValueOf = Integer.valueOf(R.string.entity_capsule_title_add_to_contact);
                    break;
                case 4:
                    numValueOf = Integer.valueOf(R.string.entity_capsule_title_website);
                    break;
                case 5:
                    numValueOf = Integer.valueOf(R.string.entity_capsule_title_email);
                    break;
                case 6:
                    numValueOf = Integer.valueOf(R.string.entity_capsule_title_add_event);
                    break;
                case 7:
                    numValueOf = Integer.valueOf(R.string.entity_capsule_title_add_reminder);
                    break;
                case 8:
                    numValueOf = Integer.valueOf(R.string.entity_capsule_title_convert);
                    break;
                case 9:
                    numValueOf = Integer.valueOf(R.string.entity_capsule_title_map);
                    break;
                case 10:
                    numValueOf = Integer.valueOf(R.string.entity_capsule_title_transfer_money);
                    break;
                default:
                    numValueOf = null;
                    break;
            }
            return (numValueOf == null || (string = context.getString(numValueOf.intValue())) == null) ? str : string;
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10958a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f10959b;

        static {
            int[] iArr = new int[EntityType.values().length];
            try {
                iArr[EntityType.URL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntityType.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10958a = iArr;
            int[] iArr2 = new int[CapsuleActionType.values().length];
            try {
                iArr2[CapsuleActionType.ENTITY_CALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_SEND_MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_ADD_CONTACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_WEBSITE.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_EMAIL.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_ADD_EVENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_ADD_REMINDER.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_CONVERT_UNIT.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_MAP.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_BANK_ACCOUNT_NUMBER.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[CapsuleActionType.TRANSLATE.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[CapsuleActionType.ADD_TO_NOTE.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[CapsuleActionType.COPY_ALL.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[CapsuleActionType.WALLET_COUPON.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[CapsuleActionType.WALLET_BOARDING_PASS.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[CapsuleActionType.WALLET_MEMBERSHIP.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_VIEW_EVENT.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[CapsuleActionType.OTHER.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
            f10959b = iArr2;
        }
    }

    static {
        Logger.f13199a.getClass();
        f10949h = Logger.Companion.m6513b("EntityCapsuleConverter");
    }

    public EntityCapsuleConverter(Context context, ScreenAiViewModel screenAiViewModel, Function0 function0, RunnableC9794b runnableC9794b) {
        AbstractC6405j.m14278f(screenAiViewModel, "screenAiViewModel");
        this.f10950a = context;
        this.f10951b = screenAiViewModel;
        this.f10952c = function0;
        this.f10953d = runnableC9794b;
        this.f10954e = new TextClassificationWrapper(context);
        this.f10955f = new AtomicReference();
    }

    /* JADX INFO: renamed from: a */
    public final void m5742a(String str, long j11, Pair pair, Function2 function2) {
        LoggerBase loggerBase = f10949h;
        loggerBase.mo6511c(AbstractC8471a.m17545f(str.length(), "createEntityCapsule, text.length: "), new Object[0]);
        C0915p1 c0915p1M6489e = CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6491c(new EntityCapsuleConverter$createEntityCapsule$1(this, str, pair, null)).m6492d(new EntityCapsuleConverter$createEntityCapsule$2(function2, j11, null)), null, null, 15);
        loggerBase.m6514d(AbstractC8471a.m17545f(str.length(), "putNewClassifyJob, job, text: "), new Object[0]);
        Job job = (Job) this.f10955f.getAndSet(c0915p1M6489e);
        if (job == null || job.mo2411T() || !job.mo2415a() || job.isCancelled()) {
            return;
        }
        loggerBase.mo6509a("putNewClassifyJob, cancel previous classifyText job", new Object[0]);
        job.mo2419e(AbstractC0878d0.m2359a("a new request arrived", null));
    }
}
