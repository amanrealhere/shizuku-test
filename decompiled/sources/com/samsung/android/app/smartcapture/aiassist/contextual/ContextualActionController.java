package com.samsung.android.app.smartcapture.aiassist.contextual;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import com.samsung.android.app.sdk.deepsky.textextraction.action.ActionManager;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityIconStyle;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualActionController;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionTypeKt;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.MultimodalEntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.util.CapsuleIconResolver;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.aiassist.util.LockScreenHelper;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineErrorCode;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.Event;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.Reservation;
import com.samsung.android.app.smartcapture.solution.model.StructuredData;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mh.RunnableC7272e;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import p526wg.C11450b;
import p610zc.C13113q;
import ru.EnumC9174a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualActionController;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ContextualActionController {

    /* JADX INFO: renamed from: i */
    public static final LocalTime f10222i;

    /* JADX INFO: renamed from: a */
    public final Context f10223a;

    /* JADX INFO: renamed from: b */
    public final ScreenAiViewModel f10224b;

    /* JADX INFO: renamed from: c */
    public final Function1 f10225c;

    /* JADX INFO: renamed from: d */
    public final LoggerBase f10226d;

    /* JADX INFO: renamed from: e */
    public final LayoutInflater f10227e;

    /* JADX INFO: renamed from: f */
    public final RunnableC7272e f10228f;

    /* JADX INFO: renamed from: g */
    public Bitmap f10229g;

    /* JADX INFO: renamed from: h */
    public TextData f10230h;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualActionController$Companion;", "", "<init>", "()V", "EXTRA_IMAGE_URI", "", "EXTRA_OCR_RESULT", "NO_END_TIME", "Ljava/time/LocalTime;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10231a;

        static {
            int[] iArr = new int[Classification.values().length];
            try {
                iArr[Classification.BOARDING_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Classification.COUPON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Classification.MEMBERSHIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Classification.EVENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Classification.RESERVATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f10231a = iArr;
        }
    }

    static {
        new Companion(0);
        LocalTime localTimeOf = LocalTime.of(23, 59, 59);
        AbstractC6405j.m14277e(localTimeOf, "of(...)");
        f10222i = localTimeOf;
    }

    public ContextualActionController(Context context, ScreenAiViewModel screenAiViewModel, C11450b closingCallback) {
        AbstractC6405j.m14278f(screenAiViewModel, "screenAiViewModel");
        AbstractC6405j.m14278f(closingCallback, "closingCallback");
        this.f10223a = context;
        this.f10224b = screenAiViewModel;
        this.f10225c = closingCallback;
        Logger.f13199a.getClass();
        this.f10226d = Logger.Companion.m6513b("ContextualActionController");
        this.f10227e = LayoutInflater.from(context);
        this.f10228f = new RunnableC7272e(27, this);
    }

    /* JADX INFO: renamed from: a */
    public static C13113q m5541a(MultimodalEntity multimodalEntity) {
        Classification classification = multimodalEntity.f16688c;
        StructuredData structuredData = multimodalEntity.f16692g;
        int i11 = WhenMappings.f10231a[classification.ordinal()];
        if (i11 == 4) {
            C13113q c13113q = new C13113q();
            c13113q.m22593y("Classification", "Schedule");
            if (structuredData != null) {
                Event event = (Event) structuredData;
                C13113q c13113q2 = new C13113q();
                c13113q2.m22593y("Title", event.getName());
                c13113q2.m22593y("StartPlace", event.getLocation());
                LocalDateTime localDateTimeM5543d = m5543d(event.getStartDate());
                LocalDateTime localDateTimeM5543d2 = m5543d(event.getEndDate());
                if (localDateTimeM5543d != null) {
                    c13113q2.m22591w(Integer.valueOf(localDateTimeM5543d.getYear()), "StartYear");
                    c13113q2.m22591w(Integer.valueOf(localDateTimeM5543d.getMonthValue()), "StartMonth");
                    c13113q2.m22591w(Integer.valueOf(localDateTimeM5543d.getDayOfMonth()), "StartDay");
                    c13113q2.m22593y("StartTime", localDateTimeM5543d.getHour() + ":" + localDateTimeM5543d.getMinute());
                }
                if (localDateTimeM5543d2 != null) {
                    c13113q2.m22591w(Integer.valueOf(localDateTimeM5543d2.getYear()), "EndYear");
                    c13113q2.m22591w(Integer.valueOf(localDateTimeM5543d2.getMonthValue()), "EndMonth");
                    c13113q2.m22591w(Integer.valueOf(localDateTimeM5543d2.getDayOfMonth()), "EndDay");
                    c13113q2.m22593y("EndTime", localDateTimeM5543d2.getHour() + ":" + localDateTimeM5543d2.getMinute());
                }
                c13113q2.m22592x("AllDay", Boolean.valueOf(m5542c(localDateTimeM5543d, localDateTimeM5543d2)));
                String strM7882d = event.getRRule();
                if (strM7882d != null) {
                    c13113q2.m22593y("RRule", strM7882d);
                }
                c13113q.m22590v("Schedule", c13113q2);
            }
            return c13113q;
        }
        if (i11 != 5) {
            return multimodalEntity.f16690e;
        }
        C13113q c13113q3 = new C13113q();
        c13113q3.m22593y("Classification", "Schedule");
        if (structuredData != null) {
            Reservation reservation = (Reservation) structuredData;
            C13113q c13113q4 = new C13113q();
            c13113q4.m22593y("Title", reservation.getName());
            String strM7900h = reservation.getTo();
            String str = null;
            if (strM7900h == null || strM7900h.length() == 0) {
                strM7900h = null;
            }
            if (strM7900h != null) {
                c13113q4.m22593y("EndPlace", strM7900h);
            } else {
                String strM7895c = reservation.getFrom();
                if (strM7895c != null && strM7895c.length() != 0) {
                    str = strM7895c;
                }
                if (str != null) {
                    c13113q4.m22593y("StartPlace", str);
                }
            }
            LocalDateTime localDateTimeM5543d3 = m5543d(reservation.getStart());
            LocalDateTime localDateTimeM5543d4 = m5543d(reservation.getEnd());
            if (localDateTimeM5543d3 != null) {
                c13113q4.m22591w(Integer.valueOf(localDateTimeM5543d3.getYear()), "StartYear");
                c13113q4.m22591w(Integer.valueOf(localDateTimeM5543d3.getMonthValue()), "StartMonth");
                c13113q4.m22591w(Integer.valueOf(localDateTimeM5543d3.getDayOfMonth()), "StartDay");
                c13113q4.m22593y("StartTime", localDateTimeM5543d3.getHour() + ":" + localDateTimeM5543d3.getMinute());
            }
            if (localDateTimeM5543d4 != null) {
                c13113q4.m22591w(Integer.valueOf(localDateTimeM5543d4.getYear()), "EndYear");
                c13113q4.m22591w(Integer.valueOf(localDateTimeM5543d4.getMonthValue()), "EndMonth");
                c13113q4.m22591w(Integer.valueOf(localDateTimeM5543d4.getDayOfMonth()), "EndDay");
                c13113q4.m22593y("EndTime", localDateTimeM5543d4.getHour() + ":" + localDateTimeM5543d4.getMinute());
            }
            c13113q4.m22592x("AllDay", Boolean.valueOf(m5542c(localDateTimeM5543d3, localDateTimeM5543d4)));
            c13113q4.m22593y("ReservationNumber", reservation.getCode() + "\n" + reservation.getReservedItem() + "\n" + reservation.getSeatNumber());
            c13113q3.m22590v("Schedule", c13113q4);
        }
        return c13113q3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5542c(LocalDateTime localDateTime, LocalDateTime localDateTime2) {
        LocalTime localTime;
        if (localDateTime == null) {
            return false;
        }
        LocalTime localTime2 = localDateTime.toLocalTime();
        LocalTime localTime3 = LocalTime.MIDNIGHT;
        if (AbstractC6405j.m14274b(localTime2, localTime3)) {
            return localDateTime2 == null || (localTime = localDateTime2.toLocalTime()) == null || localTime.equals(f10222i) || localTime.equals(localTime3);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static LocalDateTime m5543d(String str) {
        Object objM20541a;
        Object objM20541a2;
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
        try {
            objM20541a = LocalDateTime.parse(str, dateTimeFormatterOfPattern);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (Result.m14262a(objM20541a) != null) {
            try {
                objM20541a = LocalDateTime.parse(LocalDate.now().getYear() + "-" + str, dateTimeFormatterOfPattern);
            } catch (Throwable th3) {
                objM20541a = AbstractC11267qe.m20541a(th3);
            }
        }
        if (Result.m14262a(objM20541a) != null) {
            try {
                objM20541a = LocalDateTime.parse(str + "T00:00:00", dateTimeFormatterOfPattern);
            } catch (Throwable th4) {
                objM20541a = AbstractC11267qe.m20541a(th4);
            }
        }
        if (Result.m14262a(objM20541a) != null) {
            try {
                objM20541a2 = LocalDateTime.parse(LocalDate.now().getYear() + "-" + str + "T00:00:00", dateTimeFormatterOfPattern);
            } catch (Throwable th5) {
                objM20541a2 = AbstractC11267qe.m20541a(th5);
            }
            objM20541a = objM20541a2;
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        return (LocalDateTime) objM20541a;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00de A[Catch: Exception -> 0x00e8, TryCatch #0 {Exception -> 0x00e8, blocks: (B:43:0x00ce, B:45:0x00de, B:47:0x00e3, B:46:0x00e1), top: B:63:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1 A[Catch: Exception -> 0x00e8, TryCatch #0 {Exception -> 0x00e8, blocks: (B:43:0x00ce, B:45:0x00de, B:47:0x00e3, B:46:0x00e1), top: B:63:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:53:0x0105  */
    /* JADX WARN: Code duplicated, block: B:56:0x0113  */
    /* JADX WARN: Code duplicated, block: B:57:0x0115  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x00b3, please report this as an issue */
    /* JADX INFO: renamed from: b */
    public final MultimodalEntityCapsule m5544b(final MultimodalEntity multimodalEntity, final boolean z9) {
        CapsuleAction capsuleAction;
        CapsuleAction capsuleAction2;
        Uri iconUri;
        ActionType actionTypeM5982a;
        Uri uriM6077b;
        Uri uri;
        EntityIconStyle entityIconStyle;
        C13113q c13113qM5541a = multimodalEntity.f16690e;
        Classification classification = multimodalEntity.f16688c;
        if (z9 && c13113qM5541a.f48318a.isEmpty()) {
            c13113qM5541a = null;
        }
        if (c13113qM5541a == null) {
            c13113qM5541a = m5541a(multimodalEntity);
        }
        boolean zIsEmpty = c13113qM5541a.f48318a.isEmpty();
        LoggerBase loggerBase = this.f10226d;
        if (zIsEmpty) {
            loggerBase.mo6510b("MultimodalEntityCapsule: jsonObject " + classification + " is empty", new Object[0]);
            return null;
        }
        Uri uri2 = multimodalEntity.f16691f;
        Context context = this.f10223a;
        final ActionManager actionManager = new ActionManager(context, uri2, c13113qM5541a);
        if (!actionManager.isSupportAction()) {
            loggerBase.mo6510b("MultimodalEntityCapsule: capsuleAction " + classification + " is not supported", new Object[0]);
            return null;
        }
        final ActionType actionTypeM5983a = ActionTypeKt.m5983a(actionManager.getClassification());
        String classification2 = actionManager.getClassification();
        int iHashCode = classification2.hashCode();
        if (iHashCode != 653222902) {
            if (iHashCode != 691810669) {
                if (iHashCode != 2024260678 || !classification2.equals("Coupon")) {
                    if (z9) {
                        capsuleAction = CapsuleAction.SEARCH;
                    } else {
                        capsuleAction2 = null;
                    }
                    if (capsuleAction2 == null) {
                        loggerBase.mo6510b("MultimodalEntityCapsule: capsuleAction " + classification + " is invalid", new Object[0]);
                        return null;
                    }
                    try {
                        String title = actionManager.getTitle();
                        try {
                            CommonUtil.f12429a.getClass();
                            Rune.f13043a.getClass();
                            if (Rune.m6398q()) {
                                entityIconStyle = EntityIconStyle.APP_ICON;
                            } else {
                                entityIconStyle = EntityIconStyle.DEFAULT;
                            }
                            iconUri = actionManager.getIconUri(entityIconStyle);
                        } catch (Exception e2) {
                            loggerBase.mo6510b(String.valueOf(e2.getMessage()), new Object[0]);
                            iconUri = Uri.EMPTY;
                        }
                        if (actionTypeM5983a == null) {
                            ActionType.INSTANCE.getClass();
                            actionTypeM5982a = ActionType.Companion.m5982a(multimodalEntity);
                        } else {
                            actionTypeM5982a = actionTypeM5983a;
                        }
                        CapsuleIconResolver.f12425a.getClass();
                        uriM6077b = CapsuleIconResolver.m6077b(context, actionTypeM5982a);
                        if (uriM6077b == null) {
                            uri = iconUri;
                        } else {
                            uri = uriM6077b;
                        }
                        AbstractC6405j.m14275c(uri);
                        return new MultimodalEntityCapsule(title, actionTypeM5982a, uri, capsuleAction2, new Function0() { // from class: ug.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                LocalTime localTime = ContextualActionController.f10222i;
                                LockScreenHelper lockScreenHelper = LockScreenHelper.f12442a;
                                final ContextualActionController contextualActionController = this.f41550a;
                                Context context2 = contextualActionController.f10223a;
                                final ActionType actionType = actionTypeM5983a;
                                final boolean z11 = z9;
                                final MultimodalEntity multimodalEntity2 = multimodalEntity;
                                final ActionManager actionManager2 = actionManager;
                                LockScreenHelper.m6095a(lockScreenHelper, context2, new Function0() { // from class: com.samsung.android.app.smartcapture.aiassist.contextual.a
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        LocalTime localTime2 = ContextualActionController.f10222i;
                                        C6237f c6237f = AbstractC0899k0.f3948a;
                                        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ContextualActionController$getDeepskyActionCapsule$1$1$1(contextualActionController, actionType, z11, multimodalEntity2, actionManager2, null), 3);
                                        return Unit.f28134a;
                                    }
                                });
                                return Unit.f28134a;
                            }
                        });
                    } catch (Exception e11) {
                        loggerBase.mo6510b(String.valueOf(e11.getMessage()), new Object[0]);
                        return null;
                    }
                }
                capsuleAction = CapsuleAction.ADD_TO_SAMSUNG_WALLET_COUPONS;
            } else {
                if (!classification2.equals("Boardingpass")) {
                    if (z9) {
                        capsuleAction = CapsuleAction.SEARCH;
                    } else {
                        capsuleAction2 = null;
                    }
                    if (capsuleAction2 == null) {
                        loggerBase.mo6510b("MultimodalEntityCapsule: capsuleAction " + classification + " is invalid", new Object[0]);
                        return null;
                    }
                    String title2 = actionManager.getTitle();
                    CommonUtil.f12429a.getClass();
                    Rune.f13043a.getClass();
                    if (Rune.m6398q()) {
                        entityIconStyle = EntityIconStyle.APP_ICON;
                    } else {
                        entityIconStyle = EntityIconStyle.DEFAULT;
                    }
                    iconUri = actionManager.getIconUri(entityIconStyle);
                    if (actionTypeM5983a == null) {
                        ActionType.INSTANCE.getClass();
                        actionTypeM5982a = ActionType.Companion.m5982a(multimodalEntity);
                    } else {
                        actionTypeM5982a = actionTypeM5983a;
                    }
                    CapsuleIconResolver.f12425a.getClass();
                    uriM6077b = CapsuleIconResolver.m6077b(context, actionTypeM5982a);
                    if (uriM6077b == null) {
                        uri = iconUri;
                    } else {
                        uri = uriM6077b;
                    }
                    AbstractC6405j.m14275c(uri);
                    return new MultimodalEntityCapsule(title2, actionTypeM5982a, uri, capsuleAction2, new Function0() { // from class: ug.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            LocalTime localTime = ContextualActionController.f10222i;
                            LockScreenHelper lockScreenHelper = LockScreenHelper.f12442a;
                            final ContextualActionController contextualActionController = this.f41550a;
                            Context context2 = contextualActionController.f10223a;
                            final ActionType actionType = actionTypeM5983a;
                            final boolean z11 = z9;
                            final MultimodalEntity multimodalEntity2 = multimodalEntity;
                            final ActionManager actionManager2 = actionManager;
                            LockScreenHelper.m6095a(lockScreenHelper, context2, new Function0() { // from class: com.samsung.android.app.smartcapture.aiassist.contextual.a
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    LocalTime localTime2 = ContextualActionController.f10222i;
                                    C6237f c6237f = AbstractC0899k0.f3948a;
                                    AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ContextualActionController$getDeepskyActionCapsule$1$1$1(contextualActionController, actionType, z11, multimodalEntity2, actionManager2, null), 3);
                                    return Unit.f28134a;
                                }
                            });
                            return Unit.f28134a;
                        }
                    });
                }
                capsuleAction = CapsuleAction.ADD_TO_SAMSUNG_WALLET_BOARDING_PASS;
            }
        } else {
            if (!classification2.equals("Membership")) {
                if (z9) {
                    capsuleAction = CapsuleAction.SEARCH;
                } else {
                    capsuleAction2 = null;
                }
                if (capsuleAction2 == null) {
                    loggerBase.mo6510b("MultimodalEntityCapsule: capsuleAction " + classification + " is invalid", new Object[0]);
                    return null;
                }
                String title3 = actionManager.getTitle();
                CommonUtil.f12429a.getClass();
                Rune.f13043a.getClass();
                if (Rune.m6398q()) {
                    entityIconStyle = EntityIconStyle.APP_ICON;
                } else {
                    entityIconStyle = EntityIconStyle.DEFAULT;
                }
                iconUri = actionManager.getIconUri(entityIconStyle);
                if (actionTypeM5983a == null) {
                    ActionType.INSTANCE.getClass();
                    actionTypeM5982a = ActionType.Companion.m5982a(multimodalEntity);
                } else {
                    actionTypeM5982a = actionTypeM5983a;
                }
                CapsuleIconResolver.f12425a.getClass();
                uriM6077b = CapsuleIconResolver.m6077b(context, actionTypeM5982a);
                if (uriM6077b == null) {
                    uri = iconUri;
                } else {
                    uri = uriM6077b;
                }
                AbstractC6405j.m14275c(uri);
                return new MultimodalEntityCapsule(title3, actionTypeM5982a, uri, capsuleAction2, new Function0() { // from class: ug.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        LocalTime localTime = ContextualActionController.f10222i;
                        LockScreenHelper lockScreenHelper = LockScreenHelper.f12442a;
                        final ContextualActionController contextualActionController = this.f41550a;
                        Context context2 = contextualActionController.f10223a;
                        final ActionType actionType = actionTypeM5983a;
                        final boolean z11 = z9;
                        final MultimodalEntity multimodalEntity2 = multimodalEntity;
                        final ActionManager actionManager2 = actionManager;
                        LockScreenHelper.m6095a(lockScreenHelper, context2, new Function0() { // from class: com.samsung.android.app.smartcapture.aiassist.contextual.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                LocalTime localTime2 = ContextualActionController.f10222i;
                                C6237f c6237f = AbstractC0899k0.f3948a;
                                AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ContextualActionController$getDeepskyActionCapsule$1$1$1(contextualActionController, actionType, z11, multimodalEntity2, actionManager2, null), 3);
                                return Unit.f28134a;
                            }
                        });
                        return Unit.f28134a;
                    }
                });
            }
            capsuleAction = CapsuleAction.ADD_TO_SAMSUNG_WALLET_MEMBERSHIP;
        }
        capsuleAction2 = capsuleAction;
        if (capsuleAction2 == null) {
            loggerBase.mo6510b("MultimodalEntityCapsule: capsuleAction " + classification + " is invalid", new Object[0]);
            return null;
        }
        String title4 = actionManager.getTitle();
        CommonUtil.f12429a.getClass();
        Rune.f13043a.getClass();
        if (Rune.m6398q()) {
            entityIconStyle = EntityIconStyle.APP_ICON;
        } else {
            entityIconStyle = EntityIconStyle.DEFAULT;
        }
        iconUri = actionManager.getIconUri(entityIconStyle);
        if (actionTypeM5983a == null) {
            ActionType.INSTANCE.getClass();
            actionTypeM5982a = ActionType.Companion.m5982a(multimodalEntity);
        } else {
            actionTypeM5982a = actionTypeM5983a;
        }
        CapsuleIconResolver.f12425a.getClass();
        uriM6077b = CapsuleIconResolver.m6077b(context, actionTypeM5982a);
        if (uriM6077b == null) {
            uri = iconUri;
        } else {
            uri = uriM6077b;
        }
        AbstractC6405j.m14275c(uri);
        return new MultimodalEntityCapsule(title4, actionTypeM5982a, uri, capsuleAction2, new Function0() { // from class: ug.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocalTime localTime = ContextualActionController.f10222i;
                LockScreenHelper lockScreenHelper = LockScreenHelper.f12442a;
                final ContextualActionController contextualActionController = this.f41550a;
                Context context2 = contextualActionController.f10223a;
                final ActionType actionType = actionTypeM5983a;
                final boolean z11 = z9;
                final MultimodalEntity multimodalEntity2 = multimodalEntity;
                final ActionManager actionManager2 = actionManager;
                LockScreenHelper.m6095a(lockScreenHelper, context2, new Function0() { // from class: com.samsung.android.app.smartcapture.aiassist.contextual.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        LocalTime localTime2 = ContextualActionController.f10222i;
                        C6237f c6237f = AbstractC0899k0.f3948a;
                        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ContextualActionController$getDeepskyActionCapsule$1$1$1(contextualActionController, actionType, z11, multimodalEntity2, actionManager2, null), 3);
                        return Unit.f28134a;
                    }
                });
                return Unit.f28134a;
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final Object m5545e(PipelineErrorCode pipelineErrorCode, Continuation continuation) throws Throwable {
        int i11 = pipelineErrorCode == PipelineErrorCode.NETWORK ? R.string.ai_select_no_network_connection : R.string.ai_select_no_result_found;
        C6237f c6237f = AbstractC0899k0.f3948a;
        Object objM2355M = AbstractC0878d0.m2355M(AbstractC5528m.f25392a, new ContextualActionController$showExtractionFailedToast$2(this, i11, null), continuation);
        return objM2355M == EnumC9174a.COROUTINE_SUSPENDED ? objM2355M : Unit.f28134a;
    }
}
