package com.samsung.android.app.sdk.deepsky.textextraction.action.data;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.JsonElement;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.ScheduleAction;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.DateTimeParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.TaskParameter;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7333p;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p610zc.C13112p;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001d\b\u0000\u0018\u0000 ;2\u00020\u0001:\u0001;B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u0019\u0010\u001d\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!JG\u0010'\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\rH\u0016¢\u0006\u0004\b)\u0010\u000fR\u001a\u0010*\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\fR\u001b\u00104\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\fR\u001b\u00107\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u0010\fR\u001b\u0010:\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00102\u001a\u0004\b9\u0010\u000f¨\u0006<"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/ScheduleAction;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/Action;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "imageUri", "Lzc/q;", "info", "<init>", "(Landroid/content/Context;Landroid/net/Uri;Lzc/q;)V", "", "initNotes", "()Ljava/lang/String;", "", "initAllDay", "()Z", "initLocation", "Landroid/content/Intent;", "calendarIntent", "", "putStartTime", "(Landroid/content/Intent;)V", ImageConst.KEY_PARAM_TIME, "Lkotlin/Pair;", "checkValidTime", "(Ljava/lang/String;)Lkotlin/Pair;", "putEndTime", "putRecurrence", "key", "readValue", "(Ljava/lang/String;)Ljava/lang/String;", "", "getStringTimeToInt", "(Ljava/lang/String;)I", DateTimeParameter.FIELD_YEAR, DateTimeParameter.FIELD_MONTH, DateTimeParameter.FIELD_DAY, DateTimeParameter.FIELD_HOUR, "min", "putTimeToIntent", "(IIIIILandroid/content/Intent;Ljava/lang/String;)V", "runAction", "iconUri", "Landroid/net/Uri;", "getIconUri", "()Landroid/net/Uri;", "title", "Ljava/lang/String;", DynamicActionBarProvider.METHOD_GET_DATA, "notes$delegate", "Lkotlin/Lazy;", "getNotes", "notes", "location$delegate", "getLocation", "location", "allDay$delegate", "getAllDay", TaskParameter.FIELD_ALL_DAY, "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ScheduleAction extends Action {

    /* JADX INFO: renamed from: allDay$delegate, reason: from kotlin metadata */
    private final Lazy allDay;
    private final Uri iconUri;

    /* JADX INFO: renamed from: location$delegate, reason: from kotlin metadata */
    private final Lazy location;

    /* JADX INFO: renamed from: notes$delegate, reason: from kotlin metadata */
    private final Lazy notes;
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScheduleAction(Context context, Uri imageUri, C13113q info) {
        super(context, imageUri, info);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(info, "info");
        this.iconUri = getResourceUri(R$drawable.ic_calendar_planner_schedule, context);
        String string = context.getString(R$string.add_event);
        AbstractC6405j.m14277e(string, "getString(...)");
        this.title = string;
        final int i11 = 0;
        this.notes = AbstractC11248pe.m20529b(new Function0(this) { // from class: wf.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ScheduleAction f44363b;

            {
                this.f44363b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i11;
                ScheduleAction scheduleAction = this.f44363b;
                switch (i12) {
                    case 0:
                        return scheduleAction.initNotes();
                    case 1:
                        return scheduleAction.initLocation();
                    default:
                        return Boolean.valueOf(scheduleAction.initAllDay());
                }
            }
        });
        final int i12 = 1;
        this.location = AbstractC11248pe.m20529b(new Function0(this) { // from class: wf.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ScheduleAction f44363b;

            {
                this.f44363b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i12;
                ScheduleAction scheduleAction = this.f44363b;
                switch (i13) {
                    case 0:
                        return scheduleAction.initNotes();
                    case 1:
                        return scheduleAction.initLocation();
                    default:
                        return Boolean.valueOf(scheduleAction.initAllDay());
                }
            }
        });
        final int i13 = 2;
        this.allDay = AbstractC11248pe.m20529b(new Function0(this) { // from class: wf.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ScheduleAction f44363b;

            {
                this.f44363b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i14 = i13;
                ScheduleAction scheduleAction = this.f44363b;
                switch (i14) {
                    case 0:
                        return scheduleAction.initNotes();
                    case 1:
                        return scheduleAction.initLocation();
                    default:
                        return Boolean.valueOf(scheduleAction.initAllDay());
                }
            }
        });
    }

    private final Pair checkValidTime(String time) {
        if (time == null || time.length() == 0) {
            return new Pair("00:00", Boolean.FALSE);
        }
        if (AbstractC12165o.m21672s(time, "N/A", false)) {
            return new Pair("00:00", Boolean.FALSE);
        }
        Pattern patternCompile = Pattern.compile("[am|pm]", 2);
        Pattern patternCompile2 = Pattern.compile("pm", 2);
        String strReplaceAll = patternCompile.matcher(time).replaceAll("");
        AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
        String string = AbstractC12165o.m21669X(strReplaceAll).toString();
        AbstractC6405j.m14275c(patternCompile2);
        return new Pair(string, Boolean.valueOf(patternCompile2.matcher(time).find()));
    }

    private final boolean getAllDay() {
        return ((Boolean) this.allDay.getValue()).booleanValue();
    }

    private final String getLocation() {
        return (String) this.location.getValue();
    }

    private final String getNotes() {
        return (String) this.notes.getValue();
    }

    private final int getStringTimeToInt(String key) {
        JsonElement jsonElementM22587A = getInfo().m22587A(key);
        String strMo3828t = jsonElementM22587A != null ? jsonElementM22587A.mo3828t() : null;
        if (strMo3828t == null || strMo3828t.equals("N/A") || !TextUtils.isDigitsOnly(strMo3828t)) {
            return -1;
        }
        return Integer.parseInt(strMo3828t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean initAllDay() {
        Object objM20541a;
        JsonElement jsonElementM22587A = getInfo().m22587A("AllDay");
        if (jsonElementM22587A != null) {
            if (jsonElementM22587A instanceof C13112p) {
                jsonElementM22587A = null;
            }
            if (jsonElementM22587A != null) {
                try {
                    objM20541a = Boolean.valueOf(jsonElementM22587A.mo3820h());
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                Boolean bool = (Boolean) (objM20541a instanceof C6864m ? null : objM20541a);
                if (bool != null) {
                    return bool.booleanValue();
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String initLocation() {
        String strMo3828t;
        String strMo3828t2;
        JsonElement jsonElementM22587A = getInfo().m22587A("StartPlace");
        if (jsonElementM22587A == null || (strMo3828t = jsonElementM22587A.mo3828t()) == null) {
            strMo3828t = "N/A";
        }
        JsonElement jsonElementM22587A2 = getInfo().m22587A("EndPlace");
        if (jsonElementM22587A2 == null || (strMo3828t2 = jsonElementM22587A2.mo3828t()) == null) {
            strMo3828t2 = "N/A";
        }
        return AbstractC12165o.m21669X(AbstractC12172v.m21691l(AbstractC10177l0.m19442h(strMo3828t, " ", strMo3828t2), "N/A", "", false)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String initNotes() {
        String strMo3828t;
        JsonElement jsonElementM22587A = getInfo().m22587A("ReservationNumber");
        if (jsonElementM22587A == null || (strMo3828t = jsonElementM22587A.mo3828t()) == null) {
            strMo3828t = "N/A";
        }
        return strMo3828t.equals("N/A") ? "" : strMo3828t;
    }

    private final void putEndTime(Intent calendarIntent) {
        int i11;
        int i12;
        int stringTimeToInt = getStringTimeToInt("EndYear");
        int stringTimeToInt2 = getStringTimeToInt("EndMonth");
        int stringTimeToInt3 = getStringTimeToInt("EndDay");
        JsonElement jsonElementM22587A = getInfo().m22587A("EndTime");
        Pair pairCheckValidTime = checkValidTime(jsonElementM22587A != null ? jsonElementM22587A.mo3828t() : null);
        String str = (String) pairCheckValidTime.f28131a;
        boolean zBooleanValue = ((Boolean) pairCheckValidTime.f28132b).booleanValue();
        int i13 = 0;
        if (AbstractC6405j.m14274b(str, "N/A")) {
            i11 = 0;
        } else {
            List listM21661P = AbstractC12165o.m21661P(str, new String[]{":"}, 6);
            if (listM21661P.size() == 2) {
                int i14 = Integer.parseInt((String) listM21661P.get(0));
                if (i14 < 12 && zBooleanValue) {
                    i14 += 12;
                }
                i13 = i14;
                i12 = Integer.parseInt((String) listM21661P.get(1));
            } else {
                i12 = 0;
            }
            i11 = i13;
            i13 = i12;
        }
        putTimeToIntent(stringTimeToInt, stringTimeToInt2, stringTimeToInt3, i11, i13, calendarIntent, "endTime");
    }

    private final void putRecurrence(Intent calendarIntent) {
        String value = readValue("RRule");
        if (value != null) {
            calendarIntent.putExtra("rrule", value);
        }
    }

    private final void putStartTime(Intent calendarIntent) {
        int i11;
        int i12;
        int stringTimeToInt = getStringTimeToInt("StartYear");
        int stringTimeToInt2 = getStringTimeToInt("StartMonth");
        int stringTimeToInt3 = getStringTimeToInt("StartDay");
        JsonElement jsonElementM22587A = getInfo().m22587A("StartTime");
        String strMo3828t = jsonElementM22587A != null ? jsonElementM22587A.mo3828t() : null;
        Pair pairCheckValidTime = checkValidTime(strMo3828t);
        String str = (String) pairCheckValidTime.f28131a;
        boolean zBooleanValue = ((Boolean) pairCheckValidTime.f28132b).booleanValue();
        int i13 = 0;
        if (AbstractC6405j.m14274b(str, "N/A")) {
            i11 = 0;
        } else {
            List listM21661P = AbstractC12165o.m21661P(str, new String[]{":"}, 6);
            if (listM21661P.size() == 2) {
                i13 = Integer.parseInt((String) listM21661P.get(0));
                if (i13 < 12 && zBooleanValue) {
                    i13 += 12;
                }
                i12 = Integer.parseInt((String) listM21661P.get(1));
            } else {
                i12 = 0;
            }
            i11 = i12;
        }
        Log.d("ScheduleAction", AbstractC2834b.m8494k("valid Time = ", str, " (original data was ", strMo3828t, ")"));
        putTimeToIntent(stringTimeToInt, stringTimeToInt2, stringTimeToInt3, i13, i11, calendarIntent, "beginTime");
    }

    private final void putTimeToIntent(int year, int month, int day, int hour, int min, Intent calendarIntent, String key) {
        if (AbstractC7333p.m15780j(Integer.valueOf(year), Integer.valueOf(month), Integer.valueOf(day), Integer.valueOf(hour), Integer.valueOf(min)).contains(-1)) {
            return;
        }
        try {
            AbstractC6405j.m14275c(calendarIntent.putExtra(key, LocalDateTime.of(year, month, day, hour, min).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()));
        } catch (DateTimeException e2) {
            Log.e("ScheduleAction", "Exception during convert date/time : " + e2);
        }
    }

    private final String readValue(String key) {
        Object objM20541a;
        JsonElement jsonElementM22587A = getInfo().m22587A(key);
        if (jsonElementM22587A == null) {
            return null;
        }
        if (jsonElementM22587A instanceof C13112p) {
            jsonElementM22587A = null;
        }
        if (jsonElementM22587A == null) {
            return null;
        }
        try {
            objM20541a = jsonElementM22587A.mo3828t();
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        String str = (String) objM20541a;
        if (str == null || str.length() == 0 || str.equals("N/A")) {
            return null;
        }
        return str;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.action.data.Action
    public Uri getIconUri() {
        return this.iconUri;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.action.data.Action
    public String getTitle() {
        return this.title;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.action.data.Action
    public boolean runAction() {
        LibLogger.m5344i("ScheduleAction", "runAction");
        Intent intent = new Intent("android.intent.action.INSERT", Uri.parse("content://com.android.calendar/events"));
        JsonElement jsonElementM22587A = getInfo().m22587A("Title");
        if (jsonElementM22587A != null) {
            intent.putExtra("title", jsonElementM22587A.mo3828t());
        }
        intent.putExtra("eventLocation", getLocation());
        putStartTime(intent);
        putEndTime(intent);
        putRecurrence(intent);
        intent.putExtra("description", getNotes());
        intent.putExtra(TaskParameter.FIELD_ALL_DAY, getAllDay());
        intent.setFlags(268435456);
        getContext().startActivity(intent);
        return true;
    }
}
