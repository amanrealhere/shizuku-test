package com.samsung.android.app.smartcapture.aiassist.contextual.multievent;

import android.content.ContentProviderOperation;
import android.content.Context;
import android.provider.CalendarContract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.TaskParameter;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.contextual.multievent.MultiAddEventActivity$insertSelected$1$ok$1", m18691f = "MultiAddEventActivity.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class MultiAddEventActivity$insertSelected$1$ok$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ MultiAddEventActivity f10306e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ArrayList f10307f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiAddEventActivity$insertSelected$1$ok$1(MultiAddEventActivity multiAddEventActivity, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f10306e = multiAddEventActivity;
        this.f10307f = arrayList;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new MultiAddEventActivity$insertSelected$1$ok$1(this.f10306e, this.f10307f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MultiAddEventActivity$insertSelected$1$ok$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        CalendarEventWriter calendarEventWriter = CalendarEventWriter.f10266a;
        Context applicationContext = this.f10306e.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        calendarEventWriter.getClass();
        ArrayList<EditableEvent> arrayList = this.f10307f;
        boolean z9 = true;
        if (!arrayList.isEmpty()) {
            ArrayList<ContentProviderOperation> arrayList2 = new ArrayList<>();
            String id2 = TimeZone.getDefault().getID();
            for (EditableEvent editableEvent : arrayList) {
                ContentProviderOperation.Builder builderWithValue = ContentProviderOperation.newInsert(CalendarContract.Events.CONTENT_URI).withValue("calendar_id", 1L).withValue("title", editableEvent.getTitle());
                AbstractC6405j.m14277e(builderWithValue, "withValue(...)");
                if (editableEvent.getAllDay()) {
                    LocalDate localDate = Instant.ofEpochMilli(editableEvent.getStartMillis()).atZone(ZoneId.systemDefault()).toLocalDate();
                    LocalDate localDate2 = Instant.ofEpochMilli(editableEvent.getEndMillis()).atZone(ZoneId.systemDefault()).toLocalDate();
                    builderWithValue.withValue(TaskParameter.FIELD_ALL_DAY, 1);
                    builderWithValue.withValue("eventTimezone", "UTC");
                    ZoneOffset zoneOffset = ZoneOffset.UTC;
                    builderWithValue.withValue("dtstart", Long.valueOf(localDate.atStartOfDay(zoneOffset).toInstant().toEpochMilli()));
                    builderWithValue.withValue("dtend", Long.valueOf(localDate2.plusDays(1L).atStartOfDay(zoneOffset).toInstant().toEpochMilli()));
                } else {
                    builderWithValue.withValue(TaskParameter.FIELD_ALL_DAY, 0);
                    builderWithValue.withValue("eventTimezone", id2);
                    builderWithValue.withValue("dtstart", Long.valueOf(editableEvent.getStartMillis()));
                    builderWithValue.withValue("dtend", Long.valueOf(editableEvent.getEndMillis()));
                }
                String location = editableEvent.getLocation();
                if (location != null && !AbstractC12165o.m21648C(location)) {
                    builderWithValue.withValue("eventLocation", editableEvent.getLocation());
                }
                String notes = editableEvent.getNotes();
                if (notes != null && !AbstractC12165o.m21648C(notes)) {
                    builderWithValue.withValue("description", editableEvent.getNotes());
                }
                arrayList2.add(builderWithValue.build());
            }
            try {
                applicationContext.getContentResolver().applyBatch("com.android.calendar", arrayList2);
            } catch (Exception e2) {
                CalendarEventWriter.f10267b.mo6510b(AbstractC2834b.m8492i("Failed to insert events: ", e2.getMessage()), new Object[0]);
                z9 = false;
            }
        }
        return Boolean.valueOf(z9);
    }
}
