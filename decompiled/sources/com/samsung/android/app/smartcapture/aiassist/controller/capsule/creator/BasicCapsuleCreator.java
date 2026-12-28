package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.textextraction.action.ActionManager;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.BasicCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.BasicCapsuleCommand;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionTypeKt;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.MultimodalEntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.util.CapsuleIconResolver;
import com.samsung.android.app.smartcapture.aiassist.util.LockScreenHelper;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.Event;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.Reservation;
import com.samsung.android.app.smartcapture.solution.model.StructuredData;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/BasicCapsuleCreator;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/AbstractCapsuleCreator;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BasicCapsuleCreator extends AbstractCapsuleCreator {

    /* JADX INFO: renamed from: l */
    public static final LocalTime f10918l;

    /* JADX INFO: renamed from: j */
    public final LoggerBase f10919j;

    /* JADX INFO: renamed from: k */
    public final BasicCapsuleCommand f10920k;

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/BasicCapsuleCreator$Companion;", "", "<init>", "()V", "PIN_SERVICE", "", "SMARTSELECT_EDGE_PACKAGE_NAME", "MAIN_SERVICE_CLASS_NAME", "ADD_TO_NOTES_ACTION", "ADD_TO_NOTES_TYPE", "ADD_IMAGE_TO_NOTES_TYPE", "NOTES_PACKAGE_NAME", "NOTES_ACTIVITY", "KEY_TEXT_EXTRA", "NO_END_TIME", "Ljava/time/LocalTime;", "PICK_NOTE_ACTION", "PICK_NOTE_TYPE", "PICK_IMAGE_TO_NOTES_TYPE", "PICK_NOTES_ACTIVITY", "CAPSULE_WINE_OFFSET", "", "CAPSULE_WINE_THRESHOLD", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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
        public static final /* synthetic */ int[] f10921a;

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
            try {
                iArr[Classification.MEDIA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f10921a = iArr;
        }
    }

    static {
        new Companion(0);
        LocalTime localTimeOf = LocalTime.of(23, 59, 59);
        AbstractC6405j.m14277e(localTimeOf, "of(...)");
        f10918l = localTimeOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicCapsuleCreator(Context context, Bitmap screenshot, RectF boundaryRect, ArrayList includedDataList, Function1 closingCallback, TextData textData, ScreenAiViewModel screenAiViewModel, TextExtractionViewModel textExtractionViewModel, ObjectCaptureViewModel objectCaptureViewModel, SelectedDataType selectedDataType, CapsuleUiViewModel capsuleUiViewModel) {
        super(context, screenshot, boundaryRect, includedDataList, closingCallback, textData, screenAiViewModel, textExtractionViewModel, objectCaptureViewModel, selectedDataType, capsuleUiViewModel);
        AbstractC6405j.m14278f(screenshot, "screenshot");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        AbstractC6405j.m14278f(includedDataList, "includedDataList");
        AbstractC6405j.m14278f(closingCallback, "closingCallback");
        AbstractC6405j.m14278f(screenAiViewModel, "screenAiViewModel");
        AbstractC6405j.m14278f(textExtractionViewModel, "textExtractionViewModel");
        AbstractC6405j.m14278f(objectCaptureViewModel, "objectCaptureViewModel");
        AbstractC6405j.m14278f(selectedDataType, "selectedDataType");
        Logger.f13199a.getClass();
        this.f10919j = Logger.Companion.m6513b("BasicCapsuleCreator");
        BasicCapsuleCommand.Builder builder = new BasicCapsuleCommand.Builder();
        builder.f10999c = context;
        builder.f11000d = textExtractionViewModel;
        builder.f11001e = closingCallback;
        builder.f10998b = textData;
        builder.f10997a = selectedDataType;
        builder.f11003g = screenshot;
        builder.f11002f = capsuleUiViewModel;
        builder.f11004h = boundaryRect;
        this.f10920k = builder.m5752a();
    }

    /* JADX INFO: renamed from: b */
    public static C13113q m5738b(MultimodalEntity multimodalEntity) {
        Classification classification = multimodalEntity.f16688c;
        StructuredData structuredData = multimodalEntity.f16692g;
        int i11 = WhenMappings.f10921a[classification.ordinal()];
        if (i11 == 4) {
            C13113q c13113q = new C13113q();
            c13113q.m22593y("Classification", "Schedule");
            if (structuredData != null) {
                Event event = (Event) structuredData;
                C13113q c13113q2 = new C13113q();
                c13113q2.m22593y("Title", event.getName());
                c13113q2.m22593y("StartPlace", event.getLocation());
                LocalDateTime localDateTimeM5740e = m5740e(event.getCom.samsung.android.sdk.routines.v3.data.parameter.type.EventParameter.FIELD_START_DATE java.lang.String());
                LocalDateTime localDateTimeM5740e2 = m5740e(event.getCom.samsung.android.sdk.routines.v3.data.parameter.type.EventParameter.FIELD_END_DATE java.lang.String());
                if (localDateTimeM5740e != null) {
                    c13113q2.m22591w(Integer.valueOf(localDateTimeM5740e.getYear()), "StartYear");
                    c13113q2.m22591w(Integer.valueOf(localDateTimeM5740e.getMonthValue()), "StartMonth");
                    c13113q2.m22591w(Integer.valueOf(localDateTimeM5740e.getDayOfMonth()), "StartDay");
                    c13113q2.m22593y("StartTime", localDateTimeM5740e.getHour() + ":" + localDateTimeM5740e.getMinute());
                }
                if (localDateTimeM5740e2 != null) {
                    c13113q2.m22591w(Integer.valueOf(localDateTimeM5740e2.getYear()), "EndYear");
                    c13113q2.m22591w(Integer.valueOf(localDateTimeM5740e2.getMonthValue()), "EndMonth");
                    c13113q2.m22591w(Integer.valueOf(localDateTimeM5740e2.getDayOfMonth()), "EndDay");
                    c13113q2.m22593y("EndTime", localDateTimeM5740e2.getHour() + ":" + localDateTimeM5740e2.getMinute());
                }
                c13113q2.m22592x("AllDay", Boolean.valueOf(m5739d(localDateTimeM5740e, localDateTimeM5740e2)));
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
            LocalDateTime localDateTimeM5740e3 = m5740e(reservation.getStart());
            LocalDateTime localDateTimeM5740e4 = m5740e(reservation.getEnd());
            if (localDateTimeM5740e3 != null) {
                c13113q4.m22591w(Integer.valueOf(localDateTimeM5740e3.getYear()), "StartYear");
                c13113q4.m22591w(Integer.valueOf(localDateTimeM5740e3.getMonthValue()), "StartMonth");
                c13113q4.m22591w(Integer.valueOf(localDateTimeM5740e3.getDayOfMonth()), "StartDay");
                c13113q4.m22593y("StartTime", localDateTimeM5740e3.getHour() + ":" + localDateTimeM5740e3.getMinute());
            }
            if (localDateTimeM5740e4 != null) {
                c13113q4.m22591w(Integer.valueOf(localDateTimeM5740e4.getYear()), "EndYear");
                c13113q4.m22591w(Integer.valueOf(localDateTimeM5740e4.getMonthValue()), "EndMonth");
                c13113q4.m22591w(Integer.valueOf(localDateTimeM5740e4.getDayOfMonth()), "EndDay");
                c13113q4.m22593y("EndTime", localDateTimeM5740e4.getHour() + ":" + localDateTimeM5740e4.getMinute());
            }
            c13113q4.m22592x("AllDay", Boolean.valueOf(m5739d(localDateTimeM5740e3, localDateTimeM5740e4)));
            c13113q4.m22593y("ReservationNumber", reservation.getCode() + "\n" + reservation.getReservedItem() + "\n" + reservation.getSeatNumber());
            c13113q3.m22590v("Schedule", c13113q4);
        }
        return c13113q3;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5739d(LocalDateTime localDateTime, LocalDateTime localDateTime2) {
        LocalTime localTime;
        if (localDateTime == null) {
            return false;
        }
        LocalTime localTime2 = localDateTime.toLocalTime();
        LocalTime localTime3 = LocalTime.MIDNIGHT;
        if (AbstractC6405j.m14274b(localTime2, localTime3)) {
            return localDateTime2 == null || (localTime = localDateTime2.toLocalTime()) == null || localTime.equals(f10918l) || localTime.equals(localTime3);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static LocalDateTime m5740e(String str) {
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
    /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:54:0x0101  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x00b3, please report this as an issue */
    /* JADX INFO: renamed from: c */
    public final MultimodalEntityCapsule m5741c(final MultimodalEntity multimodalEntity, final boolean z9, final boolean z11) {
        CapsuleAction capsuleAction;
        CapsuleAction capsuleAction2;
        Uri iconUri$default;
        ActionType actionTypeM5982a;
        Uri uriM6077b;
        Uri uri;
        C13113q c13113qM5738b = multimodalEntity.f16690e;
        Classification classification = multimodalEntity.f16688c;
        if (z9 && c13113qM5738b.f48318a.isEmpty()) {
            c13113qM5738b = null;
        }
        if (c13113qM5738b == null) {
            c13113qM5738b = m5738b(multimodalEntity);
        }
        boolean zIsEmpty = c13113qM5738b.f48318a.isEmpty();
        LoggerBase loggerBase = this.f10919j;
        if (zIsEmpty) {
            loggerBase.mo6510b("MultimodalEntityCapsule: jsonObject " + classification + " is empty", new Object[0]);
            return null;
        }
        Uri uri2 = multimodalEntity.f16691f;
        Context context = this.f10905a;
        final ActionManager actionManager = new ActionManager(context, uri2, c13113qM5738b);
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
                            iconUri$default = ActionManager.getIconUri$default(actionManager, null, 1, null);
                        } catch (Exception e2) {
                            loggerBase.mo6510b(String.valueOf(e2.getMessage()), new Object[0]);
                            iconUri$default = Uri.EMPTY;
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
                            uri = iconUri$default;
                        } else {
                            uri = uriM6077b;
                        }
                        AbstractC6405j.m14275c(uri);
                        return new MultimodalEntityCapsule(title, actionTypeM5982a, uri, capsuleAction2, new Function0() { // from class: zg.c
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                LocalTime localTime = BasicCapsuleCreator.f10918l;
                                LockScreenHelper lockScreenHelper = LockScreenHelper.f12442a;
                                final BasicCapsuleCreator basicCapsuleCreator = this.f48343a;
                                Context context2 = basicCapsuleCreator.f10905a;
                                final ActionType actionType = actionTypeM5983a;
                                final boolean z12 = z9;
                                final boolean z13 = z11;
                                final MultimodalEntity multimodalEntity2 = multimodalEntity;
                                final ActionManager actionManager2 = actionManager;
                                LockScreenHelper.m6095a(lockScreenHelper, context2, new Function0() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.a
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        LocalTime localTime2 = BasicCapsuleCreator.f10918l;
                                        C6237f c6237f = AbstractC0899k0.f3948a;
                                        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new BasicCapsuleCreator$getDeepskyActionCapsule$1$1$1(basicCapsuleCreator, actionType, z12, z13, multimodalEntity2, actionManager2, null), 3);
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
                    iconUri$default = ActionManager.getIconUri$default(actionManager, null, 1, null);
                    if (actionTypeM5983a == null) {
                        ActionType.INSTANCE.getClass();
                        actionTypeM5982a = ActionType.Companion.m5982a(multimodalEntity);
                    } else {
                        actionTypeM5982a = actionTypeM5983a;
                    }
                    CapsuleIconResolver.f12425a.getClass();
                    uriM6077b = CapsuleIconResolver.m6077b(context, actionTypeM5982a);
                    if (uriM6077b == null) {
                        uri = iconUri$default;
                    } else {
                        uri = uriM6077b;
                    }
                    AbstractC6405j.m14275c(uri);
                    return new MultimodalEntityCapsule(title2, actionTypeM5982a, uri, capsuleAction2, new Function0() { // from class: zg.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            LocalTime localTime = BasicCapsuleCreator.f10918l;
                            LockScreenHelper lockScreenHelper = LockScreenHelper.f12442a;
                            final BasicCapsuleCreator basicCapsuleCreator = this.f48343a;
                            Context context2 = basicCapsuleCreator.f10905a;
                            final ActionType actionType = actionTypeM5983a;
                            final boolean z12 = z9;
                            final boolean z13 = z11;
                            final MultimodalEntity multimodalEntity2 = multimodalEntity;
                            final ActionManager actionManager2 = actionManager;
                            LockScreenHelper.m6095a(lockScreenHelper, context2, new Function0() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.a
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    LocalTime localTime2 = BasicCapsuleCreator.f10918l;
                                    C6237f c6237f = AbstractC0899k0.f3948a;
                                    AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new BasicCapsuleCreator$getDeepskyActionCapsule$1$1$1(basicCapsuleCreator, actionType, z12, z13, multimodalEntity2, actionManager2, null), 3);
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
                iconUri$default = ActionManager.getIconUri$default(actionManager, null, 1, null);
                if (actionTypeM5983a == null) {
                    ActionType.INSTANCE.getClass();
                    actionTypeM5982a = ActionType.Companion.m5982a(multimodalEntity);
                } else {
                    actionTypeM5982a = actionTypeM5983a;
                }
                CapsuleIconResolver.f12425a.getClass();
                uriM6077b = CapsuleIconResolver.m6077b(context, actionTypeM5982a);
                if (uriM6077b == null) {
                    uri = iconUri$default;
                } else {
                    uri = uriM6077b;
                }
                AbstractC6405j.m14275c(uri);
                return new MultimodalEntityCapsule(title3, actionTypeM5982a, uri, capsuleAction2, new Function0() { // from class: zg.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        LocalTime localTime = BasicCapsuleCreator.f10918l;
                        LockScreenHelper lockScreenHelper = LockScreenHelper.f12442a;
                        final BasicCapsuleCreator basicCapsuleCreator = this.f48343a;
                        Context context2 = basicCapsuleCreator.f10905a;
                        final ActionType actionType = actionTypeM5983a;
                        final boolean z12 = z9;
                        final boolean z13 = z11;
                        final MultimodalEntity multimodalEntity2 = multimodalEntity;
                        final ActionManager actionManager2 = actionManager;
                        LockScreenHelper.m6095a(lockScreenHelper, context2, new Function0() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                LocalTime localTime2 = BasicCapsuleCreator.f10918l;
                                C6237f c6237f = AbstractC0899k0.f3948a;
                                AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new BasicCapsuleCreator$getDeepskyActionCapsule$1$1$1(basicCapsuleCreator, actionType, z12, z13, multimodalEntity2, actionManager2, null), 3);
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
        iconUri$default = ActionManager.getIconUri$default(actionManager, null, 1, null);
        if (actionTypeM5983a == null) {
            ActionType.INSTANCE.getClass();
            actionTypeM5982a = ActionType.Companion.m5982a(multimodalEntity);
        } else {
            actionTypeM5982a = actionTypeM5983a;
        }
        CapsuleIconResolver.f12425a.getClass();
        uriM6077b = CapsuleIconResolver.m6077b(context, actionTypeM5982a);
        if (uriM6077b == null) {
            uri = iconUri$default;
        } else {
            uri = uriM6077b;
        }
        AbstractC6405j.m14275c(uri);
        return new MultimodalEntityCapsule(title4, actionTypeM5982a, uri, capsuleAction2, new Function0() { // from class: zg.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocalTime localTime = BasicCapsuleCreator.f10918l;
                LockScreenHelper lockScreenHelper = LockScreenHelper.f12442a;
                final BasicCapsuleCreator basicCapsuleCreator = this.f48343a;
                Context context2 = basicCapsuleCreator.f10905a;
                final ActionType actionType = actionTypeM5983a;
                final boolean z12 = z9;
                final boolean z13 = z11;
                final MultimodalEntity multimodalEntity2 = multimodalEntity;
                final ActionManager actionManager2 = actionManager;
                LockScreenHelper.m6095a(lockScreenHelper, context2, new Function0() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        LocalTime localTime2 = BasicCapsuleCreator.f10918l;
                        C6237f c6237f = AbstractC0899k0.f3948a;
                        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new BasicCapsuleCreator$getDeepskyActionCapsule$1$1$1(basicCapsuleCreator, actionType, z12, z13, multimodalEntity2, actionManager2, null), 3);
                        return Unit.f28134a;
                    }
                });
                return Unit.f28134a;
            }
        });
    }
}
