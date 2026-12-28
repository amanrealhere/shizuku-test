package com.samsung.android.sdk.scs.p071ai.language;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class SpacResult implements AutoCloseable {
    private final Map<String, ParcelFileDescriptor> attachments;
    private boolean closed;
    private final String eventType;
    private final String requestId;
    private final String responseJson;

    private SpacResult(String str, String str2, String str3, Map<String, ParcelFileDescriptor> map) {
        this.requestId = str;
        this.eventType = str2;
        this.responseJson = str3;
        this.attachments = Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    private static void closeAll(Map<String, ParcelFileDescriptor> map) {
        Iterator<ParcelFileDescriptor> it = map.values().iterator();
        while (it.hasNext()) {
            closeQuietly(it.next());
        }
    }

    private static void closeAttachmentBundles(ArrayList<Bundle> arrayList) {
        if (arrayList == null) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        for (Bundle bundle : arrayList) {
            if (bundle != null) {
                try {
                    ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundle.getParcelable("spac.attachment_pfd");
                    if (parcelFileDescriptor != null && setNewSetFromMap.add(parcelFileDescriptor)) {
                        closeQuietly(parcelFileDescriptor);
                    }
                } catch (RuntimeException unused) {
                }
            }
        }
    }

    private static void closeQuietly(ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor == null) {
            return;
        }
        try {
            parcelFileDescriptor.close();
        } catch (IOException | RuntimeException unused) {
        }
    }

    public static SpacResult complete(String str) {
        return new SpacResult(str, "complete", "{}", Collections.EMPTY_MAP);
    }

    public static SpacResult fromBundle(Bundle bundle) {
        if (bundle == null) {
            throw new IllegalArgumentException("Invalid SPAC result schema");
        }
        ArrayList<Bundle> parcelableArrayList = bundle.getParcelableArrayList("spac.attachments");
        try {
            if (bundle.getInt("spac.schema_version", -1) != 1) {
                throw new IllegalArgumentException("Invalid SPAC result schema");
            }
            String string = bundle.getString("spac.request_id");
            String string2 = bundle.getString("spac.event_type");
            String string3 = bundle.getString("spac.response_json");
            if (!SpacContract.isValidRequestId(string) || string2 == null || string3 == null || string3.getBytes(StandardCharsets.UTF_8).length > 262144) {
                throw new IllegalArgumentException("Invalid SPAC result");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (parcelableArrayList == null) {
                return new SpacResult(string, string2, string3, linkedHashMap);
            }
            for (Bundle bundle2 : parcelableArrayList) {
                String string4 = bundle2.getString("spac.attachment_id");
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundle2.getParcelable("spac.attachment_pfd");
                long j11 = bundle2.getLong("spac.attachment_length", -2L);
                if (!SpacContract.isValidAttachmentId(string4) || parcelFileDescriptor == null || j11 < 0) {
                    throw new IllegalArgumentException("Invalid SPAC result attachment");
                }
                if (linkedHashMap.containsKey(string4)) {
                    throw new IllegalArgumentException("Invalid SPAC result attachment");
                }
                linkedHashMap.put(string4, parcelFileDescriptor);
            }
            return new SpacResult(string, string2, string3, linkedHashMap);
        } catch (RuntimeException e2) {
            closeAttachmentBundles(parcelableArrayList);
            throw e2;
        }
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        closeAll(this.attachments);
    }

    public Map<String, ParcelFileDescriptor> getAttachments() {
        return this.attachments;
    }

    public String getEventType() {
        return this.eventType;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getResponseJson() {
        return this.responseJson;
    }
}
