package com.samsung.android.sdk.routines.p070v3.data;

import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AudioFileParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.BooleanParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.Date;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.DateTime;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.DateTimeParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.DayPattern;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.EnumerationParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.EventParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.FileParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.Image;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ImageParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.LocationParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.NoteParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.NumberParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ObjectParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.SchemaTimeOfDay;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.StringParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.TaskParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.TimeOfDayParameter;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p334o2.C7783n;
import p434ry.C9294f0;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11735g9;
import p566xx.AbstractC12165o;
import sy.AbstractC9563b0;
import sy.AbstractC9564c;
import sy.AbstractC9575m;
import sy.AbstractC9576n;
import sy.C9567e;
import sy.C9580r;
import sy.C9583u;
import sy.C9586x;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/ParameterJsonSchemaValueSerializer;", "", "", "", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "parameters", "toSchemaCompatibleJsonString", "(Ljava/util/Map;)Ljava/lang/String;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ParameterJsonSchemaValueSerializer {
    public static final ParameterJsonSchemaValueSerializer INSTANCE = new ParameterJsonSchemaValueSerializer();

    /* JADX INFO: renamed from: a */
    public static final AbstractC9575m m8564a(Parameter parameter) {
        Object objM20541a;
        if (parameter instanceof BooleanParameter) {
            Boolean boolValueOf = Boolean.valueOf(((BooleanParameter) parameter).getValue());
            C9294f0 c9294f0 = AbstractC9576n.f39298a;
            return new C9580r(boolValueOf, false, null);
        }
        if (parameter instanceof NumberParameter) {
            BigDecimal number = ((NumberParameter) parameter).getNumber();
            return number != null ? AbstractC9576n.m18715a(number) : C9583u.INSTANCE;
        }
        if (parameter instanceof StringParameter) {
            return AbstractC9576n.m18716b(((StringParameter) parameter).getValue());
        }
        if (parameter instanceof EnumerationParameter) {
            return AbstractC9576n.m18716b(((EnumerationParameter) parameter).getValue().getIdentifier());
        }
        if (parameter instanceof DateTimeParameter) {
            ParameterJsonSchemaValueSerializer parameterJsonSchemaValueSerializer = INSTANCE;
            DateTime dateTime = ((DateTimeParameter) parameter).getDateTime();
            parameterJsonSchemaValueSerializer.getClass();
            return AbstractC9576n.m18716b(m8563a(dateTime));
        }
        if (parameter instanceof TimeOfDayParameter.Impl) {
            INSTANCE.getClass();
            ZoneOffset offset = ZoneId.systemDefault().getRules().getOffset(Instant.now());
            SchemaTimeOfDay schemaTimeOfDay = SchemaTimeOfDay.INSTANCE;
            AbstractC6405j.m14275c(offset);
            return AbstractC9576n.m18716b(schemaTimeOfDay.format((TimeOfDayParameter.Impl) parameter, offset));
        }
        if (parameter instanceof AudioFileParameter) {
            AudioFileParameter audioFileParameter = (AudioFileParameter) parameter;
            INSTANCE.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            AbstractC9563b0 element = AbstractC9576n.m18716b(audioFileParameter.getUriString());
            AbstractC6405j.m14278f(element, "element");
            String extension = audioFileParameter.getExtension();
            if (extension != null) {
                AbstractC9563b0 element2 = AbstractC9576n.m18716b(extension);
                AbstractC6405j.m14278f(element2, "element");
            }
            String fileName = audioFileParameter.getFileName();
            if (fileName != null) {
                AbstractC9563b0 element3 = AbstractC9576n.m18716b(fileName);
                AbstractC6405j.m14278f(element3, "element");
            }
            return new C9586x(linkedHashMap);
        }
        if (parameter instanceof FileParameter) {
            INSTANCE.getClass();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            AbstractC9563b0 element4 = AbstractC9576n.m18716b(((FileParameter) parameter).getUriString());
            AbstractC6405j.m14278f(element4, "element");
            return new C9586x(linkedHashMap2);
        }
        if (parameter instanceof ImageParameter) {
            ImageParameter imageParameter = (ImageParameter) parameter;
            INSTANCE.getClass();
            C7783n c7783n = new C7783n(13);
            String id2 = imageParameter.getId();
            if (id2 != null) {
                c7783n.m16459A("id", AbstractC9576n.m18716b(id2));
            }
            C7783n c7783n2 = new C7783n(13);
            Image image = imageParameter.getImage();
            String pathName = image.getPathName();
            if (pathName != null) {
                c7783n2.m16459A("pathName", AbstractC9576n.m18716b(pathName));
            }
            String uriString = image.getUriString();
            if (uriString != null) {
                c7783n2.m16459A("uriString", AbstractC9576n.m18716b(uriString));
            }
            String bitmapString = image.getBitmapString();
            if (bitmapString != null) {
                c7783n2.m16459A("bitmap", AbstractC9576n.m18716b(bitmapString));
            }
            String displayText = image.getDisplayText();
            if (displayText != null) {
                c7783n2.m16459A("displayText", AbstractC9576n.m18716b(displayText));
            }
            c7783n2.m16459A("formatType", AbstractC9576n.m18715a(Integer.valueOf(image.getFormatType())));
            DateTime createDate = image.getCreateDate();
            if (createDate != null) {
                C7783n c7783n3 = new C7783n(13);
                Date date = createDate.getDate();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                c7783n3.m16459A("date", new C9586x(linkedHashMap3));
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                c7783n3.m16459A(DateTimeParameter.FIELD_TIME_OF_DAY, new C9586x(linkedHashMap4));
                c7783n3.m16459A("timeZoneId", AbstractC9576n.m18716b(createDate.getTimeZoneId()));
                AbstractC11735g9.m21034a(c7783n3, "is24HourFormat", Boolean.valueOf(createDate.is24HourFormat()));
                c7783n2.m16459A("createDate", c7783n3.m16474j());
            }
            c7783n.m16459A("image", c7783n2.m16474j());
            String location = imageParameter.getLocation();
            if (location != null) {
                c7783n.m16459A("location", AbstractC9576n.m18716b(location));
            }
            AbstractC11735g9.m21034a(c7783n, "starred", Boolean.valueOf(imageParameter.getStarred()));
            String albumId = imageParameter.getAlbumId();
            if (albumId != null) {
                c7783n.m16459A("album_id", AbstractC9576n.m18716b(albumId));
            }
            return c7783n.m16474j();
        }
        if (parameter instanceof LocationParameter) {
            LocationParameter locationParameter = (LocationParameter) parameter;
            INSTANCE.getClass();
            C7783n c7783n4 = new C7783n(13);
            c7783n4.m16459A(IParameterKey.LONGITUDE, AbstractC9576n.m18715a(Double.valueOf(locationParameter.getLongitude())));
            c7783n4.m16459A(IParameterKey.LATITUDE, AbstractC9576n.m18715a(Double.valueOf(locationParameter.getLatitude())));
            String displayText2 = locationParameter.getDisplayText();
            if (displayText2 != null) {
                c7783n4.m16459A("displayText", AbstractC9576n.m18716b(displayText2));
            }
            String address = locationParameter.getAddress();
            if (address != null) {
                c7783n4.m16459A("address", AbstractC9576n.m18716b(address));
            }
            String city = locationParameter.getCity();
            if (city != null) {
                c7783n4.m16459A("city", AbstractC9576n.m18716b(city));
            }
            String street = locationParameter.getStreet();
            if (street != null) {
                c7783n4.m16459A("street", AbstractC9576n.m18716b(street));
            }
            String poi = locationParameter.getPoi();
            if (poi != null) {
                c7783n4.m16459A("poi", AbstractC9576n.m18716b(poi));
            }
            c7783n4.m16459A("placeType", AbstractC9576n.m18715a(Integer.valueOf(locationParameter.getPlaceType())));
            return c7783n4.m16474j();
        }
        if (parameter instanceof NoteParameter) {
            NoteParameter noteParameter = (NoteParameter) parameter;
            INSTANCE.getClass();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            String id3 = noteParameter.getId();
            if (id3 != null) {
                AbstractC9563b0 element5 = AbstractC9576n.m18716b(id3);
                AbstractC6405j.m14278f(element5, "element");
            }
            String title = noteParameter.getTitle();
            if (title != null) {
                AbstractC9563b0 element6 = AbstractC9576n.m18716b(title);
                AbstractC6405j.m14278f(element6, "element");
            }
            String content = noteParameter.getContent();
            if (content != null) {
                AbstractC9563b0 element7 = AbstractC9576n.m18716b(content);
                AbstractC6405j.m14278f(element7, "element");
            }
            String folderId = noteParameter.getFolderId();
            if (folderId != null) {
                AbstractC9563b0 element8 = AbstractC9576n.m18716b(folderId);
                AbstractC6405j.m14278f(element8, "element");
            }
            return new C9586x(linkedHashMap5);
        }
        if (parameter instanceof TaskParameter) {
            TaskParameter taskParameter = (TaskParameter) parameter;
            INSTANCE.getClass();
            C7783n c7783n5 = new C7783n(13);
            c7783n5.m16459A("id", AbstractC9576n.m18716b(taskParameter.getId()));
            c7783n5.m16459A("title", AbstractC9576n.m18716b(taskParameter.getTitle()));
            String description = taskParameter.getDescription();
            if (description != null) {
                c7783n5.m16459A("description", AbstractC9576n.m18716b(description));
            }
            Boolean completed = taskParameter.getCompleted();
            if (completed != null) {
                AbstractC11735g9.m21034a(c7783n5, TaskParameter.FIELD_COMPLETED, completed);
            }
            String taskCategoryId = taskParameter.getTaskCategoryId();
            if (taskCategoryId != null) {
                c7783n5.m16459A("taskCategoryId", AbstractC9576n.m18716b(taskCategoryId));
            }
            DateTime dateTime2 = taskParameter.getDateTime();
            if (dateTime2 != null) {
                c7783n5.m16459A("dateTime", AbstractC9576n.m18716b(m8563a(dateTime2)));
            }
            Boolean allDay = taskParameter.getAllDay();
            if (allDay != null) {
                AbstractC11735g9.m21034a(c7783n5, TaskParameter.FIELD_ALL_DAY, allDay);
            }
            String recurrenceSchedule = taskParameter.getRecurrenceSchedule();
            if (recurrenceSchedule != null) {
                c7783n5.m16459A("recurrenceSchedule", AbstractC9576n.m18716b(recurrenceSchedule));
            }
            Boolean boolIsFavorite = taskParameter.isFavorite();
            if (boolIsFavorite != null) {
                AbstractC11735g9.m21034a(c7783n5, "isFavorite", boolIsFavorite);
            }
            return c7783n5.m16474j();
        }
        if (parameter instanceof EventParameter) {
            EventParameter eventParameter = (EventParameter) parameter;
            INSTANCE.getClass();
            C7783n c7783n6 = new C7783n(13);
            c7783n6.m16459A("id", AbstractC9576n.m18716b(eventParameter.getId()));
            c7783n6.m16459A("title", AbstractC9576n.m18716b(eventParameter.getTitle()));
            String description2 = eventParameter.getDescription();
            if (description2 != null) {
                c7783n6.m16459A("description", AbstractC9576n.m18716b(description2));
            }
            DateTime startDate = eventParameter.getStartDate();
            if (startDate != null) {
                c7783n6.m16459A(EventParameter.FIELD_START_DATE, AbstractC9576n.m18716b(m8563a(startDate)));
            }
            DateTime endDate = eventParameter.getEndDate();
            if (endDate != null) {
                c7783n6.m16459A(EventParameter.FIELD_END_DATE, AbstractC9576n.m18716b(m8563a(endDate)));
            }
            List<String> attendeeIds = eventParameter.getAttendeeIds();
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(attendeeIds, 10));
            Iterator<T> it = attendeeIds.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC9576n.m18716b((String) it.next()));
            }
            c7783n6.m16459A("attendeeIds", new C9567e(arrayList));
            Boolean allDay2 = eventParameter.getAllDay();
            if (allDay2 != null) {
                AbstractC11735g9.m21034a(c7783n6, TaskParameter.FIELD_ALL_DAY, allDay2);
            }
            String location2 = eventParameter.getLocation();
            if (location2 != null) {
                c7783n6.m16459A("location", AbstractC9576n.m18716b(location2));
            }
            String recurrenceSchedule2 = eventParameter.getRecurrenceSchedule();
            if (recurrenceSchedule2 != null) {
                c7783n6.m16459A("recurrenceSchedule", AbstractC9576n.m18716b(recurrenceSchedule2));
            }
            String eventStatus = eventParameter.getEventStatus();
            if (eventStatus != null) {
                c7783n6.m16459A("eventStatus", AbstractC9576n.m18716b(eventStatus));
            }
            Boolean boolIsReadOnly = eventParameter.isReadOnly();
            if (boolIsReadOnly != null) {
                AbstractC11735g9.m21034a(c7783n6, "isReadOnly", boolIsReadOnly);
            }
            Boolean boolIsInPublicCalendar = eventParameter.isInPublicCalendar();
            if (boolIsInPublicCalendar != null) {
                AbstractC11735g9.m21034a(c7783n6, "isInPublicCalendar", boolIsInPublicCalendar);
            }
            Boolean boolIsOrganizer = eventParameter.isOrganizer();
            if (boolIsOrganizer != null) {
                AbstractC11735g9.m21034a(c7783n6, "isOrganizer", boolIsOrganizer);
            }
            String selfAttendeeStatus = eventParameter.getSelfAttendeeStatus();
            if (selfAttendeeStatus != null) {
                c7783n6.m16459A("selfAttendeeStatus", AbstractC9576n.m18716b(selfAttendeeStatus));
            }
            return c7783n6.m16474j();
        }
        if (!(parameter instanceof AlarmParameter)) {
            if (!(parameter instanceof ObjectParameter)) {
                if (!(parameter instanceof ListParameter)) {
                    throw new IllegalArgumentException("Unsupported output parameter type=" + parameter.getType());
                }
                List<Parameter> parameters = ((ListParameter) parameter).getParameters();
                ParameterJsonSchemaValueSerializer$toJsonValue$2 parameterJsonSchemaValueSerializer$toJsonValue$2 = new ParameterJsonSchemaValueSerializer$toJsonValue$2(INSTANCE);
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(parameters, 10));
                Iterator<T> it2 = parameters.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(parameterJsonSchemaValueSerializer$toJsonValue$2.invoke(it2.next()));
                }
                return new C9567e(arrayList2);
            }
            ParameterJsonSchemaValueSerializer parameterJsonSchemaValueSerializer2 = INSTANCE;
            String jsonContents = ((ObjectParameter) parameter).getJsonContents();
            parameterJsonSchemaValueSerializer2.getClass();
            try {
                AbstractC9575m abstractC9575mM18713b = AbstractC9564c.f39263d.m18713b(jsonContents);
                objM20541a = abstractC9575mM18713b instanceof C9586x ? (C9586x) abstractC9575mM18713b : null;
                if (objM20541a == null) {
                    throw new IllegalArgumentException("OBJECT parameter must contain a JSON object");
                }
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a == null) {
                return (C9586x) objM20541a;
            }
            throw new IllegalArgumentException("OBJECT parameter has invalid JSON", thM14262a);
        }
        AlarmParameter alarmParameter = (AlarmParameter) parameter;
        INSTANCE.getClass();
        C7783n c7783n7 = new C7783n(13);
        String id4 = alarmParameter.getId();
        if (id4 != null) {
            c7783n7.m16459A("id", AbstractC9576n.m18716b(id4));
        }
        String label = alarmParameter.getLabel();
        if (label != null) {
            c7783n7.m16459A(AlarmParameter.FIELD_LABEL, AbstractC9576n.m18716b(label));
        }
        TimeOfDayParameter.Impl timeOfDay = alarmParameter.getTimeOfDay();
        ZoneOffset offset2 = ZoneId.systemDefault().getRules().getOffset(Instant.now());
        SchemaTimeOfDay schemaTimeOfDay2 = SchemaTimeOfDay.INSTANCE;
        AbstractC6405j.m14275c(offset2);
        c7783n7.m16459A(DateTimeParameter.FIELD_TIME_OF_DAY, AbstractC9576n.m18716b(schemaTimeOfDay2.format(timeOfDay, offset2)));
        String alarmStatus = alarmParameter.getAlarmStatus();
        if (alarmStatus != null) {
            c7783n7.m16459A("alarmStatus", AbstractC9576n.m18716b(alarmStatus));
        }
        DayPattern dayPattern = alarmParameter.getDayPattern();
        if (dayPattern != null) {
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            Date date2 = dayPattern.getDate();
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            String recurrencePattern = dayPattern.getRecurrencePattern();
            if (recurrencePattern != null) {
                AbstractC9563b0 element9 = AbstractC9576n.m18716b(recurrencePattern);
                AbstractC6405j.m14278f(element9, "element");
            }
            c7783n7.m16459A("dayPattern", new C9586x(linkedHashMap6));
        }
        return c7783n7.m16474j();
    }

    public static final String toSchemaCompatibleJsonString(Map<String, ? extends Parameter> parameters) {
        AbstractC6405j.m14278f(parameters, "parameters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Parameter> entry : parameters.entrySet()) {
            String key = entry.getKey();
            AbstractC9575m element = m8564a(entry.getValue());
            AbstractC6405j.m14278f(key, "key");
            AbstractC6405j.m14278f(element, "element");
        }
        return new C9586x(linkedHashMap).toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m8563a(DateTime dateTime) {
        LocalDateTime localDateTimeOf = LocalDateTime.of(dateTime.getYear(), dateTime.getMonth(), dateTime.getDay(), dateTime.getHours(), dateTime.getMinutes(), dateTime.getSeconds() == 60 ? 59 : dateTime.getSeconds(), dateTime.getTimeOfDay().getNanos());
        String str = OffsetDateTime.of(localDateTimeOf, ZoneId.of(dateTime.getTimeZoneId()).getRules().getOffset(localDateTimeOf)).format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        int seconds = dateTime.getSeconds();
        AbstractC6405j.m14275c(str);
        return seconds == 60 ? AbstractC12165o.m21657L(17, 19, str, "60").toString() : str;
    }
}
