package com.aether.contactsaver;

import android.content.ContentProviderOperation;
import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ContactsSaver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u000f\u001a\u00020\u0004J&\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0004J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\nJ\"\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u000eJ\u000e\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nJt\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001c2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2:\b\u0002\u0010\u001d\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020#\u0018\u00010\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/aether/contactsaver/ContactsSaver;", "", "()V", "MODE_PLAIN", "", "MODE_PREFIX", "MODE_SERIES", "PHONE_RE", "Ljava/util/regex/Pattern;", "buildVcf", "", "base", "mode", "numbers", "", "seriesStart", "displayName", "number", "series", "extractNumbers", "text", "filterUnsaved", "c", "Landroid/content/Context;", "nums", "normalize", "raw", "saveAll", "Lkotlin/Pair;", "onProgress", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "done", "total", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactsSaver {
    public static final ContactsSaver INSTANCE = new ContactsSaver();
    public static final int MODE_PLAIN = 2;
    public static final int MODE_PREFIX = 1;
    public static final int MODE_SERIES = 0;
    private static final Pattern PHONE_RE;

    static {
        Pattern patternCompile = Pattern.compile("[+][0-9][0-9\\s\\-()]{7,15}");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        PHONE_RE = patternCompile;
    }

    private ContactsSaver() {
    }

    private static final void saveAll$addOps(ArrayList<ContentProviderOperation> arrayList, String str, String str2) {
        int size = arrayList.size();
        arrayList.add(ContentProviderOperation.newInsert(ContactsContract.RawContacts.CONTENT_URI).withValue("account_type", null).withValue("account_name", null).withYieldAllowed(true).build());
        arrayList.add(ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI).withValueBackReference("raw_contact_id", size).withValue("mimetype", "vnd.android.cursor.item/name").withValue("data1", str2).withYieldAllowed(true).build());
        arrayList.add(ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI).withValueBackReference("raw_contact_id", size).withValue("mimetype", "vnd.android.cursor.item/phone_v2").withValue("data1", str).withValue("data2", 2).withYieldAllowed(true).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Pair saveAll$default(ContactsSaver contactsSaver, Context context, String str, int i, List list, Function2 function2, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            function2 = null;
        }
        return contactsSaver.saveAll(context, str, i, list, function2);
    }

    public final String buildVcf(String base, int mode, List<String> numbers, int seriesStart) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : numbers) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            sb.append("BEGIN:VCARD\nVERSION:3.0\nFN:").append(mode == 0 ? INSTANCE.displayName(base, mode, str, seriesStart + i) : INSTANCE.displayName(base, mode, str, 0)).append("\nTEL;TYPE=CELL:").append(str).append("\nEND:VCARD\n");
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String displayName(String base, int mode, String number, int series) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(number, "number");
        switch (mode) {
            case 0:
                return base + " " + series;
            case 1:
                return base + number;
            default:
                return number;
        }
    }

    public final List<String> extractNumbers(String text) throws IOException {
        String str = text;
        if (str == null || StringsKt.isBlank(str)) {
            return CollectionsKt.emptyList();
        }
        Matcher matcher = PHONE_RE.matcher(text);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            String strGroup = matcher.group();
            Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
            String string = StringsKt.trim((CharSequence) strGroup).toString();
            String str2 = string;
            StringBuilder sb = new StringBuilder();
            int length = str2.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str2.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            int length2 = string2.length();
            if (8 <= length2 && length2 < 16) {
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    public final List<String> filterUnsaved(Context c, List<String> nums) throws IOException {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(nums, "nums");
        List<String> list = nums;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.normalize((String) it.next()));
        }
        HashSet hashSet = CollectionsKt.toHashSet(arrayList);
        HashSet hashSet2 = new HashSet();
        Cursor cursorQuery = c.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"data1"}, null, null, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                while (cursor2.moveToNext()) {
                    ContactsSaver contactsSaver = INSTANCE;
                    String string = cursor2.getString(0);
                    if (string == null) {
                        string = "";
                    } else {
                        Intrinsics.checkNotNull(string);
                    }
                    hashSet2.add(contactsSaver.normalize(string));
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : hashSet) {
            if (!hashSet2.contains((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final String normalize(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String strReplace = new Regex("[\\s\\-()]").replace(StringsKt.trim((CharSequence) raw).toString(), "");
        return !StringsKt.startsWith$default(strReplace, "+", false, 2, (Object) null) ? "+" + strReplace : strReplace;
    }

    public final Pair<Integer, Integer> saveAll(Context c, String base, int mode, List<String> numbers, Function2<? super Integer, ? super Integer, Unit> onProgress) throws IOException {
        String str;
        c = c;
        base = base;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        List<String> listFilterUnsaved = filterUnsaved(c, numbers);
        if (listFilterUnsaved.isEmpty()) {
            return new Pair<>(0, 0);
        }
        int size = listFilterUnsaved.size();
        int i = 0;
        int size2 = 0;
        for (List<String> list : CollectionsKt.chunked(listFilterUnsaved, 50)) {
            ArrayList<ContentProviderOperation> arrayList = new ArrayList<>(list.size() * 3);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Iterator it2 = it;
                String str2 = (String) it.next();
                switch (mode) {
                    case 0:
                        if (!StringsKt.isBlank(base)) {
                            str2 = base + " " + ContactStore.INSTANCE.seriesNext(c);
                        }
                        break;
                    case 1:
                        if (!StringsKt.isBlank(base)) {
                            str2 = base + str2;
                        }
                        break;
                    default:
                        break;
                }
                saveAll$addOps(arrayList, str2, str2);
                it = it2;
            }
            try {
                c.getContentResolver().applyBatch("com.android.contacts", arrayList);
                size2 += list.size();
            } catch (Exception e) {
                Exception exc = e;
                for (String str3 : list) {
                    exc = exc;
                    switch (mode) {
                        case 0:
                            str = StringsKt.isBlank(base) ? str3 : base + " " + ContactStore.INSTANCE.seriesNext(c);
                            break;
                        case 1:
                            str = StringsKt.isBlank(base) ? str3 : base + str3;
                            break;
                        default:
                            str = str3;
                            break;
                    }
                    String str4 = str;
                    ArrayList<ContentProviderOperation> arrayList2 = new ArrayList<>(3);
                    saveAll$addOps(arrayList2, str3, str4);
                    try {
                        c.getContentResolver().applyBatch("com.android.contacts", arrayList2);
                        size2++;
                    } catch (Exception e2) {
                        i++;
                    }
                }
            }
            if (onProgress != null) {
                onProgress.invoke(Integer.valueOf(size2), Integer.valueOf(size));
            }
            c = c;
            base = base;
        }
        return new Pair<>(Integer.valueOf(size2), Integer.valueOf(i));
    }
}
