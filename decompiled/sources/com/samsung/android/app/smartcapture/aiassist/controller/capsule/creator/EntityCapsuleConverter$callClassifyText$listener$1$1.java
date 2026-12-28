package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextLinks;
import com.samsung.android.app.sdk.deepsky.classifier.TextClassifierExtraUtils;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditableEvent;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.MultiAddEventActivity;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.TextEventResolver;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.util.ReminderUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.TextClassificationWrapper;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.EventParameter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import lu.C6867p;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.EntityCapsuleConverter$callClassifyText$listener$1$1", m18691f = "EntityCapsuleConverter.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class EntityCapsuleConverter$callClassifyText$listener$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ TextClassification f10960H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ RemoteAction f10961L;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ EntityCapsuleConverter f10962e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f10963f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f10964s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityCapsuleConverter$callClassifyText$listener$1$1(EntityCapsuleConverter entityCapsuleConverter, String str, String str2, TextClassification textClassification, RemoteAction remoteAction, Continuation continuation) {
        super(2, continuation);
        this.f10962e = entityCapsuleConverter;
        this.f10963f = str;
        this.f10964s = str2;
        this.f10960H = textClassification;
        this.f10961L = remoteAction;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new EntityCapsuleConverter$callClassifyText$listener$1$1(this.f10962e, this.f10963f, this.f10964s, this.f10960H, this.f10961L, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws PendingIntent.CanceledException {
        EntityCapsuleConverter$callClassifyText$listener$1$1 entityCapsuleConverter$callClassifyText$listener$1$1 = (EntityCapsuleConverter$callClassifyText$listener$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        entityCapsuleConverter$callClassifyText$listener$1$1.invokeSuspend(unit);
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0076  */
    /* JADX WARN: Code duplicated, block: B:58:0x0199  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:80:0x024f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0251  */
    /* JADX WARN: Code duplicated, block: B:85:0x0295  */
    /* JADX WARN: Code duplicated, block: B:86:0x029a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.time.LocalDateTime, java.time.chrono.ChronoLocalDateTime] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws PendingIntent.CanceledException {
        EditableEvent editableEvent;
        List listM15779i;
        EditableEvent editableEvent2;
        OffsetDateTime offsetDateTime;
        boolean z9;
        LocalDateTime localDateTimePlusHours;
        long epochMilli;
        long epochMilli2;
        ZonedDateTime zonedDateTimeAtZoneSameInstant;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        EntityCapsuleConverter entityCapsuleConverter = this.f10962e;
        Context context = entityCapsuleConverter.f10950a;
        ScreenAiViewModel screenAiViewModel = entityCapsuleConverter.f10951b;
        Rune.f13043a.getClass();
        EditableEvent editableEvent3 = null;
        if (Rune.m6394m()) {
            screenAiViewModel.getClass();
            if (ScreenAiViewModel.m5636q(context)) {
                Bitmap bitmap = (Bitmap) entityCapsuleConverter.f10952c.invoke();
                EditableEvent.Companion companion = EditableEvent.INSTANCE;
                List list = screenAiViewModel.m5643r(bitmap, new MultimodalEntity(new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), 0.0f, Classification.EVENT, false, null, null, 442)).data;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof MultimodalEntity) {
                        arrayList.add(obj2);
                    }
                }
                companion.getClass();
                editableEvent = (EditableEvent) AbstractC7332o.m15722J(EditableEvent.Companion.m5574c(arrayList));
            } else {
                editableEvent = null;
            }
        } else {
            editableEvent = null;
        }
        boolean zEquals = this.f10963f.equals("sec.actions.intent.CREATE_EVENT");
        RemoteAction remoteAction = this.f10961L;
        if (zEquals) {
            MultiAddEventActivity.Companion companion2 = MultiAddEventActivity.f10294A2;
            if (editableEvent == null) {
                TextEventResolver textEventResolver = TextEventResolver.f10308a;
                TextClassificationWrapper wrapper = entityCapsuleConverter.f10954e;
                String entityText = TextClassifierExtraUtils.getEntityText(this.f10960H, remoteAction);
                textEventResolver.getClass();
                AbstractC6405j.m14278f(wrapper, "wrapper");
                String str = this.f10964s;
                if (!AbstractC12165o.m21648C(str)) {
                    TextLinks textLinksGenerateLinks = wrapper.f17617a.generateLinks(TextClassificationWrapper.m8269a(str, AbstractC7333p.m15779i(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_DATETIME)));
                    AbstractC6405j.m14277e(textLinksGenerateLinks, "generateLinks(...)");
                    Collection<TextLinks.TextLink> links = textLinksGenerateLinks.getLinks();
                    AbstractC6405j.m14277e(links, "getLinks(...)");
                    ArrayList arrayListM15718F = AbstractC7332o.m15718F(links);
                    ArrayList<TextLinks.TextLink> arrayList2 = new ArrayList();
                    for (Object obj3 : arrayListM15718F) {
                        if (AbstractC6405j.m14274b(((TextLinks.TextLink) obj3).getEntity(0), IGPPDBInterface.IRequestQueue.FIELD_REQUEST_DATETIME)) {
                            arrayList2.add(obj3);
                        }
                    }
                    ArrayList<Pair> arrayList3 = new ArrayList();
                    for (TextLinks.TextLink textLink : arrayList2) {
                        String string = textLink.getExtras().getString(EventParameter.FIELD_START_DATE);
                        Pair pair = string != null ? new Pair(string, textLink.getExtras().getString(EventParameter.FIELD_END_DATE)) : null;
                        if (pair != null) {
                            arrayList3.add(pair);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Pair pair2 : arrayList3) {
                        String startStr = (String) pair2.f28131a;
                        String str2 = (String) pair2.f28132b;
                        EditableEvent.Companion companion3 = EditableEvent.INSTANCE;
                        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                        AbstractC6405j.m14277e(zoneIdSystemDefault, "systemDefault(...)");
                        companion3.getClass();
                        AbstractC6405j.m14278f(startStr, "startStr");
                        try {
                            ?? localDateTime = OffsetDateTime.parse(startStr).atZoneSameInstant(zoneIdSystemDefault).toLocalDateTime();
                            if (str2 != null) {
                                try {
                                    offsetDateTime = OffsetDateTime.parse(str2);
                                } catch (DateTimeParseException unused) {
                                    offsetDateTime = null;
                                }
                            } else {
                                offsetDateTime = null;
                            }
                            LocalDateTime localDateTime2 = (offsetDateTime == null || (zonedDateTimeAtZoneSameInstant = offsetDateTime.atZoneSameInstant(zoneIdSystemDefault)) == null) ? 0 : zonedDateTimeAtZoneSameInstant.toLocalDateTime();
                            if (!AbstractC6405j.m14274b(localDateTime.toLocalTime(), LocalTime.MIDNIGHT)) {
                                z9 = false;
                            } else if (AbstractC6405j.m14274b(localDateTime2 != 0 ? localDateTime2.toLocalTime() : null, LocalTime.of(23, 59, 59))) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (z9) {
                                epochMilli = localDateTime.toLocalDate().atStartOfDay(zoneIdSystemDefault).toInstant().toEpochMilli();
                                AbstractC6405j.m14275c(localDateTime2);
                                epochMilli2 = localDateTime2.toLocalDate().atStartOfDay(zoneIdSystemDefault).toInstant().toEpochMilli();
                            } else {
                                if (localDateTime2 != 0) {
                                    boolean zIsAfter = localDateTime2.isAfter(localDateTime);
                                    localDateTimePlusHours = localDateTime2;
                                    if (!zIsAfter) {
                                        localDateTimePlusHours = localDateTime.plusHours(1L);
                                    }
                                } else {
                                    localDateTimePlusHours = localDateTime.plusHours(1L);
                                }
                                epochMilli = localDateTime.atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
                                epochMilli2 = localDateTimePlusHours.atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
                            }
                            editableEvent2 = new EditableEvent("", null, null, epochMilli, epochMilli2, z9, false, 70, null);
                        } catch (DateTimeParseException unused2) {
                            editableEvent2 = null;
                        }
                        if (editableEvent2 != null) {
                            arrayList4.add(editableEvent2);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj4 : arrayList4) {
                        EditableEvent editableEvent4 = (EditableEvent) obj4;
                        if (hashSet.add(new C6867p(Long.valueOf(editableEvent4.getStartMillis()), Long.valueOf(editableEvent4.getEndMillis()), Boolean.valueOf(editableEvent4.getAllDay())))) {
                            arrayList5.add(obj4);
                        }
                    }
                    boolean zIsEmpty = arrayList5.isEmpty();
                    listM15779i = arrayList5;
                    if (zIsEmpty) {
                        if (entityText != null) {
                            EditableEvent.Companion companion4 = EditableEvent.INSTANCE;
                            ZoneId zoneIdSystemDefault2 = ZoneId.systemDefault();
                            AbstractC6405j.m14277e(zoneIdSystemDefault2, "systemDefault(...)");
                            companion4.getClass();
                            try {
                                LocalDate localDate = LocalDate.parse(entityText, DateTimeFormatter.ISO_LOCAL_DATE.withResolverStyle(ResolverStyle.SMART));
                                editableEvent3 = new EditableEvent("", null, null, localDate.atStartOfDay(zoneIdSystemDefault2).toInstant().toEpochMilli(), localDate.atStartOfDay(zoneIdSystemDefault2).toInstant().toEpochMilli(), true, false, 70, null);
                            } catch (DateTimeParseException unused3) {
                            }
                            if (editableEvent3 != null) {
                                listM15779i = AbstractC7333p.m15779i(editableEvent3);
                            } else {
                                EditableEvent.Companion companion5 = EditableEvent.INSTANCE;
                                ZoneId zoneIdSystemDefault3 = ZoneId.systemDefault();
                                AbstractC6405j.m14277e(zoneIdSystemDefault3, "systemDefault(...)");
                                LocalDateTime localDateTimeNow = LocalDateTime.now(zoneIdSystemDefault3);
                                AbstractC6405j.m14277e(localDateTimeNow, "now(...)");
                                companion5.getClass();
                                listM15779i = AbstractC7333p.m15779i(EditableEvent.Companion.m5572a(zoneIdSystemDefault3, localDateTimeNow));
                            }
                        } else {
                            EditableEvent.Companion companion6 = EditableEvent.INSTANCE;
                            ZoneId zoneIdSystemDefault4 = ZoneId.systemDefault();
                            AbstractC6405j.m14277e(zoneIdSystemDefault4, "systemDefault(...)");
                            LocalDateTime localDateTimeNow2 = LocalDateTime.now(zoneIdSystemDefault4);
                            AbstractC6405j.m14277e(localDateTimeNow2, "now(...)");
                            companion6.getClass();
                            listM15779i = AbstractC7333p.m15779i(EditableEvent.Companion.m5572a(zoneIdSystemDefault4, localDateTimeNow2));
                        }
                    }
                } else if (entityText != null) {
                    EditableEvent.Companion companion7 = EditableEvent.INSTANCE;
                    ZoneId zoneIdSystemDefault5 = ZoneId.systemDefault();
                    AbstractC6405j.m14277e(zoneIdSystemDefault5, "systemDefault(...)");
                    companion7.getClass();
                    LocalDate localDate2 = LocalDate.parse(entityText, DateTimeFormatter.ISO_LOCAL_DATE.withResolverStyle(ResolverStyle.SMART));
                    editableEvent3 = new EditableEvent("", null, null, localDate2.atStartOfDay(zoneIdSystemDefault5).toInstant().toEpochMilli(), localDate2.atStartOfDay(zoneIdSystemDefault5).toInstant().toEpochMilli(), true, false, 70, null);
                    if (editableEvent3 != null) {
                        listM15779i = AbstractC7333p.m15779i(editableEvent3);
                    } else {
                        EditableEvent.Companion companion8 = EditableEvent.INSTANCE;
                        ZoneId zoneIdSystemDefault6 = ZoneId.systemDefault();
                        AbstractC6405j.m14277e(zoneIdSystemDefault6, "systemDefault(...)");
                        LocalDateTime localDateTimeNow3 = LocalDateTime.now(zoneIdSystemDefault6);
                        AbstractC6405j.m14277e(localDateTimeNow3, "now(...)");
                        companion8.getClass();
                        listM15779i = AbstractC7333p.m15779i(EditableEvent.Companion.m5572a(zoneIdSystemDefault6, localDateTimeNow3));
                    }
                } else {
                    EditableEvent.Companion companion9 = EditableEvent.INSTANCE;
                    ZoneId zoneIdSystemDefault7 = ZoneId.systemDefault();
                    AbstractC6405j.m14277e(zoneIdSystemDefault7, "systemDefault(...)");
                    LocalDateTime localDateTimeNow4 = LocalDateTime.now(zoneIdSystemDefault7);
                    AbstractC6405j.m14277e(localDateTimeNow4, "now(...)");
                    companion9.getClass();
                    listM15779i = AbstractC7333p.m15779i(EditableEvent.Companion.m5572a(zoneIdSystemDefault7, localDateTimeNow4));
                }
                editableEvent = (EditableEvent) AbstractC7332o.m15720H(listM15779i);
            }
            List listM15779i2 = AbstractC7333p.m15779i(editableEvent);
            companion2.getClass();
            MultiAddEventActivity.Companion.m5581a(context, listM15779i2);
        } else if (editableEvent != null) {
            ReminderUtils.f11285a.getClass();
            Intent intent = new Intent("com.samsung.android.app.reminder.action.ReminderAddView");
            intent.setPackage("com.samsung.android.app.reminder");
            intent.setFlags(268435456);
            intent.putExtra("type", "smartsuggestion");
            intent.putExtra("package", "com.samsung.android.app.smartcapture.aiassist");
            intent.putExtra("primary_text", editableEvent.getTitle());
            intent.putExtra("primary_time", ReminderUtils.m5812a(editableEvent.getStartMillis(), editableEvent.getAllDay()));
            intent.putExtra("secondary_time", ReminderUtils.m5812a(editableEvent.getEndMillis(), editableEvent.getAllDay()));
            intent.putExtra("is_all_day", editableEvent.getAllDay() ? 1 : 0);
            context.startActivity(intent);
        } else {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            remoteAction.getActionIntent().send(activityOptionsMakeBasic.toBundle());
        }
        entityCapsuleConverter.f10953d.run();
        return Unit.f28134a;
    }
}
