package g0;

import f1.g;

public abstract class j {
    public static String a(String str, String str2) {
        g.e(str, "tableName");
        g.e(str2, "triggerType");
        return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
    }
}
