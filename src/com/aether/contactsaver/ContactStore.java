package com.aether.contactsaver;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: compiled from: ContactStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010J\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0018\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u0019\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0004J\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/aether/contactsaver/ContactStore;", "", "()V", "KEY_NUMBERS", "", "KEY_PREFIX", "KEY_SERIES", "KEY_SOURCE", "MAX_CAPTURED", "", "PREFS", "addNumbers", "", "c", "Landroid/content/Context;", "newNums", "", "clear", ContactStore.KEY_NUMBERS, "", "prefs", "Landroid/content/SharedPreferences;", "seriesCurrent", "seriesNext", "seriesReset", "setSource", "pkg", "source", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactStore {
    public static final ContactStore INSTANCE = new ContactStore();
    private static final String KEY_NUMBERS = "numbers";
    public static final String KEY_PREFIX = "prefix";
    public static final String KEY_SERIES = "series_count";
    public static final String KEY_SOURCE = "source_pkg";
    private static final int MAX_CAPTURED = 2000;
    private static final String PREFS = "contact_saver";

    private ContactStore() {
    }

    private final SharedPreferences prefs(Context c) {
        SharedPreferences sharedPreferences = c.getSharedPreferences(PREFS, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final synchronized void addNumbers(Context c, Collection<String> newNums) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(newNums, "newNums");
        if (newNums.isEmpty()) {
            return;
        }
        SharedPreferences sharedPreferencesPrefs = prefs(c);
        String string = sharedPreferencesPrefs.getString(KEY_NUMBERS, "[]");
        if (string == null) {
            string = "[]";
        }
        JSONArray jSONArray = new JSONArray(string);
        HashSet hashSet = new HashSet(jSONArray.length() + newNums.size());
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(jSONArray.getString(i));
        }
        boolean z = false;
        for (String str : newNums) {
            if (hashSet.size() >= MAX_CAPTURED) {
                break;
            } else if (hashSet.add(str)) {
                z = true;
            }
        }
        if (z) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                jSONArray2.put((String) it.next());
            }
            sharedPreferencesPrefs.edit().putString(KEY_NUMBERS, jSONArray2.toString()).apply();
        }
    }

    public final void clear(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        prefs(c).edit().remove(KEY_NUMBERS).apply();
    }

    public final List<String> numbers(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        String string = prefs(c).getString(KEY_NUMBERS, "[]");
        JSONArray jSONArray = new JSONArray(string != null ? string : "[]");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(jSONArray.getString(i));
        }
        return arrayList;
    }

    public final int seriesCurrent(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return prefs(c).getInt(KEY_SERIES, 0);
    }

    public final int seriesNext(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        SharedPreferences sharedPreferencesPrefs = prefs(c);
        int i = sharedPreferencesPrefs.getInt(KEY_SERIES, 0) + 1;
        sharedPreferencesPrefs.edit().putInt(KEY_SERIES, i).apply();
        return i;
    }

    public final void seriesReset(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        prefs(c).edit().putInt(KEY_SERIES, 0).apply();
    }

    public final void setSource(Context c, String pkg) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        prefs(c).edit().putString(KEY_SOURCE, pkg).apply();
    }

    public final String source(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        String string = prefs(c).getString(KEY_SOURCE, CaptureService.PKG_WHATSAPP);
        return string == null ? CaptureService.PKG_WHATSAPP : string;
    }
}
