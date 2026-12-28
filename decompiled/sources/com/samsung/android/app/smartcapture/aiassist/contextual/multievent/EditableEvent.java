package com.samsung.android.app.smartcapture.aiassist.contextual.multievent;

import androidx.annotation.Keep;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.model.Event;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.Reservation;
import com.samsung.android.app.smartcapture.solution.model.StructuredData;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.TaskParameter;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0001/BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003JS\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010*\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001f¨\u00060"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/multievent/EditableEvent;", "", "title", "", "location", "notes", "startMillis", "", "endMillis", TaskParameter.FIELD_ALL_DAY, "", "selected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJZZ)V", DynamicActionBarProvider.METHOD_GET_DATA, "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getLocation", "setLocation", "getNotes", "setNotes", "getStartMillis", "()J", "setStartMillis", "(J)V", "getEndMillis", "setEndMillis", "getAllDay", "()Z", "setAllDay", "(Z)V", "getSelected", "setSelected", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class EditableEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final LocalTime NO_END_TIME;
    private boolean allDay;
    private long endMillis;
    private String location;
    private String notes;
    private boolean selected;
    private long startMillis;
    private String title;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/multievent/EditableEvent$Companion;", "", "<init>", "()V", "Ljava/time/LocalTime;", "NO_END_TIME", "Ljava/time/LocalTime;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static EditableEvent m5572a(ZoneId zoneId, LocalDateTime localDateTime) {
            LocalDateTime localDateTimePlusHours = localDateTime.truncatedTo(ChronoUnit.HOURS).plusHours(1L);
            return new EditableEvent("", null, null, localDateTimePlusHours.atZone(zoneId).toInstant().toEpochMilli(), localDateTimePlusHours.plusHours(1L).atZone(zoneId).toInstant().toEpochMilli(), false, false, 70, null);
        }

        /* JADX INFO: renamed from: b */
        public static EditableEvent m5573b(String str, String str2, ZoneId zoneId, LocalDateTime localDateTime) {
            LocalDate localDateMinusDays;
            LocalDateTime localDateTimeM5575d = m5575d(str, localDateTime);
            if (localDateTimeM5575d == null) {
                return null;
            }
            LocalDateTime localDateTimeM5575d2 = m5575d(str2, localDateTime);
            LocalTime localTime = localDateTimeM5575d.toLocalTime();
            LocalTime localTime2 = LocalTime.MIDNIGHT;
            if (!AbstractC6405j.m14274b(localTime, localTime2) || (localDateTimeM5575d2 != null && !AbstractC6405j.m14274b(localDateTimeM5575d2.toLocalTime(), EditableEvent.NO_END_TIME) && !AbstractC6405j.m14274b(localDateTimeM5575d2.toLocalTime(), localTime2))) {
                if (localDateTimeM5575d2 == null || !localDateTimeM5575d2.isAfter(localDateTimeM5575d)) {
                    localDateTimeM5575d2 = localDateTimeM5575d.plusHours(1L);
                }
                return new EditableEvent(null, null, null, localDateTimeM5575d.atZone(zoneId).toInstant().toEpochMilli(), localDateTimeM5575d2.atZone(zoneId).toInstant().toEpochMilli(), false, false, Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER, null);
            }
            LocalDate localDate = localDateTimeM5575d.toLocalDate();
            if (localDateTimeM5575d2 == null) {
                localDateMinusDays = localDate;
            } else {
                localDateMinusDays = (AbstractC6405j.m14274b(localDateTimeM5575d2.toLocalTime(), localTime2) && localDateTimeM5575d2.toLocalDate().isAfter(localDate)) ? localDateTimeM5575d2.toLocalDate().minusDays(1L) : localDateTimeM5575d2.toLocalDate();
            }
            long epochMilli = localDate.atStartOfDay(zoneId).toInstant().toEpochMilli();
            AbstractC6405j.m14275c(localDateMinusDays);
            if (localDate.compareTo((Object) localDateMinusDays) < 0) {
                localDate = localDateMinusDays;
            }
            return new EditableEvent(null, null, null, epochMilli, localDate.atStartOfDay(zoneId).toInstant().toEpochMilli(), true, false, 71, null);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00bc A[PHI: r3
          0x00bc: PHI (r3v13 java.lang.String) = (r3v6 java.lang.String), (r3v14 java.lang.String) binds: [B:38:0x00c8, B:32:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:35:0x00be  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        public static ArrayList m5574c(ArrayList arrayList) {
            String str;
            Object objCopy$default;
            Object objCopy$default2;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                StructuredData structuredData = ((MultimodalEntity) it.next()).f16692g;
                Object obj = null;
                if (structuredData instanceof Event) {
                    Companion companion = EditableEvent.INSTANCE;
                    Event event = (Event) structuredData;
                    ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                    AbstractC6405j.m14277e(zoneIdSystemDefault, "systemDefault(...)");
                    LocalDateTime localDateTimeNow = LocalDateTime.now(zoneIdSystemDefault);
                    AbstractC6405j.m14277e(localDateTimeNow, "now(...)");
                    companion.getClass();
                    String strM7880b = event.getLocation();
                    String str2 = (strM7880b == null || AbstractC12165o.m21648C(strM7880b)) ? null : strM7880b;
                    EditableEvent editableEventM5573b = m5573b(event.getCom.samsung.android.sdk.routines.v3.data.parameter.type.EventParameter.FIELD_START_DATE java.lang.String(), event.getCom.samsung.android.sdk.routines.v3.data.parameter.type.EventParameter.FIELD_END_DATE java.lang.String(), zoneIdSystemDefault, localDateTimeNow);
                    if (editableEventM5573b == null || (objCopy$default2 = EditableEvent.copy$default(editableEventM5573b, event.getName(), str2, null, 0L, 0L, false, false, 124, null)) == null) {
                        objCopy$default = EditableEvent.copy$default(m5572a(zoneIdSystemDefault, localDateTimeNow), event.getName(), str2, null, 0L, 0L, false, false, 124, null);
                        obj = objCopy$default;
                    } else {
                        obj = objCopy$default2;
                    }
                } else if (structuredData instanceof Reservation) {
                    Companion companion2 = EditableEvent.INSTANCE;
                    Reservation reservation = (Reservation) structuredData;
                    ZoneId zoneIdSystemDefault2 = ZoneId.systemDefault();
                    AbstractC6405j.m14277e(zoneIdSystemDefault2, "systemDefault(...)");
                    LocalDateTime localDateTimeNow2 = LocalDateTime.now(zoneIdSystemDefault2);
                    AbstractC6405j.m14277e(localDateTimeNow2, "now(...)");
                    companion2.getClass();
                    String strM7896d = reservation.getName();
                    if (strM7896d == null) {
                        strM7896d = "";
                    }
                    String str3 = strM7896d;
                    String strM7900h = reservation.getTo();
                    if (strM7900h == null) {
                        strM7900h = reservation.getFrom();
                        if (strM7900h != null || strM7900h.length() <= 0) {
                            str = null;
                        } else {
                            str = strM7900h;
                        }
                    } else {
                        if (strM7900h.length() <= 0) {
                            strM7900h = null;
                        }
                        if (strM7900h == null) {
                            strM7900h = reservation.getFrom();
                            if (strM7900h != null) {
                            }
                            str = null;
                        } else {
                            str = strM7900h;
                        }
                    }
                    ArrayList arrayListM15704u = AbstractC7329l.m15704u(new String[]{reservation.getCode(), reservation.getReservedItem(), reservation.getSeatNumber()});
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : arrayListM15704u) {
                        if (!AbstractC12165o.m21648C((String) obj2)) {
                            arrayList3.add(obj2);
                        }
                    }
                    ArrayList arrayList4 = !arrayList3.isEmpty() ? arrayList3 : null;
                    String strM15727O = arrayList4 != null ? AbstractC7332o.m15727O(arrayList4, "\n", null, null, null, 62) : null;
                    EditableEvent editableEventM5573b2 = m5573b(reservation.getStart(), reservation.getEnd(), zoneIdSystemDefault2, localDateTimeNow2);
                    if (editableEventM5573b2 == null || (objCopy$default = EditableEvent.copy$default(editableEventM5573b2, str3, str, strM15727O, 0L, 0L, false, false, MOCRLang.KANNADA, null)) == null) {
                        objCopy$default = EditableEvent.copy$default(m5572a(zoneIdSystemDefault2, localDateTimeNow2), str3, str, strM15727O, 0L, 0L, false, false, MOCRLang.KANNADA, null);
                    }
                    obj = objCopy$default;
                }
                if (obj != null) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        }

        /* JADX INFO: renamed from: d */
        public static LocalDateTime m5575d(String str, LocalDateTime localDateTime) {
            Object objM20541a;
            Object objM20541a2;
            if (str == null || str.length() == 0) {
                return null;
            }
            DateTimeFormatter dateTimeFormatterWithResolverStyle = DateTimeFormatter.ISO_LOCAL_DATE_TIME.withResolverStyle(ResolverStyle.SMART);
            try {
                objM20541a = LocalDateTime.parse(str, dateTimeFormatterWithResolverStyle);
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            if (Result.m14262a(objM20541a) != null) {
                try {
                    objM20541a = LocalDateTime.parse(localDateTime.getYear() + "-" + str, dateTimeFormatterWithResolverStyle);
                } catch (Throwable th3) {
                    objM20541a = AbstractC11267qe.m20541a(th3);
                }
            }
            if (Result.m14262a(objM20541a) != null) {
                try {
                    objM20541a = LocalDateTime.parse(str.concat("T00:00:00"), dateTimeFormatterWithResolverStyle);
                } catch (Throwable th4) {
                    objM20541a = AbstractC11267qe.m20541a(th4);
                }
            }
            if (Result.m14262a(objM20541a) != null) {
                try {
                    objM20541a2 = LocalDateTime.parse(localDateTime.getYear() + "-" + str + "T00:00:00", dateTimeFormatterWithResolverStyle);
                } catch (Throwable th5) {
                    objM20541a2 = AbstractC11267qe.m20541a(th5);
                }
                objM20541a = objM20541a2;
            }
            return (LocalDateTime) (objM20541a instanceof C6864m ? null : objM20541a);
        }

        private Companion() {
        }
    }

    static {
        LocalTime localTimeOf = LocalTime.of(23, 59, 59);
        AbstractC6405j.m14277e(localTimeOf, "of(...)");
        NO_END_TIME = localTimeOf;
    }

    public EditableEvent(String title, String str, String str2, long j11, long j12, boolean z9, boolean z11) {
        AbstractC6405j.m14278f(title, "title");
        this.title = title;
        this.location = str;
        this.notes = str2;
        this.startMillis = j11;
        this.endMillis = j12;
        this.allDay = z9;
        this.selected = z11;
    }

    public static /* synthetic */ EditableEvent copy$default(EditableEvent editableEvent, String str, String str2, String str3, long j11, long j12, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = editableEvent.title;
        }
        if ((i11 & 2) != 0) {
            str2 = editableEvent.location;
        }
        if ((i11 & 4) != 0) {
            str3 = editableEvent.notes;
        }
        if ((i11 & 8) != 0) {
            j11 = editableEvent.startMillis;
        }
        if ((i11 & 16) != 0) {
            j12 = editableEvent.endMillis;
        }
        if ((i11 & 32) != 0) {
            z9 = editableEvent.allDay;
        }
        if ((i11 & 64) != 0) {
            z11 = editableEvent.selected;
        }
        long j13 = j12;
        long j14 = j11;
        String str4 = str3;
        return editableEvent.copy(str, str2, str4, j14, j13, z9, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getStartMillis() {
        return this.startMillis;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getEndMillis() {
        return this.endMillis;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getAllDay() {
        return this.allDay;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    public final EditableEvent copy(String title, String location, String notes, long startMillis, long endMillis, boolean allDay, boolean selected) {
        AbstractC6405j.m14278f(title, "title");
        return new EditableEvent(title, location, notes, startMillis, endMillis, allDay, selected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditableEvent)) {
            return false;
        }
        EditableEvent editableEvent = (EditableEvent) other;
        return AbstractC6405j.m14274b(this.title, editableEvent.title) && AbstractC6405j.m14274b(this.location, editableEvent.location) && AbstractC6405j.m14274b(this.notes, editableEvent.notes) && this.startMillis == editableEvent.startMillis && this.endMillis == editableEvent.endMillis && this.allDay == editableEvent.allDay && this.selected == editableEvent.selected;
    }

    public final boolean getAllDay() {
        return this.allDay;
    }

    public final long getEndMillis() {
        return this.endMillis;
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final long getStartMillis() {
        return this.startMillis;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.location;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.notes;
        return Boolean.hashCode(this.selected) + AbstractC0073a.m151c(AbstractC0073a.m153e(AbstractC0073a.m153e((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, this.startMillis, 31), this.endMillis, 31), 31, this.allDay);
    }

    public final void setAllDay(boolean z9) {
        this.allDay = z9;
    }

    public final void setEndMillis(long j11) {
        this.endMillis = j11;
    }

    public final void setLocation(String str) {
        this.location = str;
    }

    public final void setNotes(String str) {
        this.notes = str;
    }

    public final void setSelected(boolean z9) {
        this.selected = z9;
    }

    public final void setStartMillis(long j11) {
        this.startMillis = j11;
    }

    public final void setTitle(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        String str = this.title;
        String str2 = this.location;
        String str3 = this.notes;
        long j11 = this.startMillis;
        long j12 = this.endMillis;
        boolean z9 = this.allDay;
        boolean z11 = this.selected;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("EditableEvent(title=", str, ", location=", str2, ", notes=");
        sbM17555p.append(str3);
        sbM17555p.append(", startMillis=");
        sbM17555p.append(j11);
        sbM17555p.append(", endMillis=");
        sbM17555p.append(j12);
        sbM17555p.append(", allDay=");
        sbM17555p.append(z9);
        sbM17555p.append(", selected=");
        sbM17555p.append(z11);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }

    public /* synthetic */ EditableEvent(String str, String str2, String str3, long j11, long j12, boolean z9, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, j11, j12, (i11 & 32) != 0 ? false : z9, (i11 & 64) != 0 ? true : z11);
    }
}
