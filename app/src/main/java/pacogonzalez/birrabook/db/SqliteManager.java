package pacogonzalez.birrabook.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

import pacogonzalez.birrabook.model.Birra;

public class SqliteManager extends SQLiteOpenHelper {

    private static SqliteManager bdManager;

    private static final String DATABASE_NAME = "birras.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_BIRRAS = "birras";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NOMBRE = "nombre";
    private static final String COLUMN_TIPO = "tipo";
    private static final String COLUMN_NACIONALIDAD = "nacionalidad";
    private static final String COLUMN_IBU = "ibu";
    private static final String COLUMN_ALCOHOL = "alcohol";
    private static final String COLUMN_DESCRIPCION = "descripcion";

    private interface SQLQueries {
       String CREATE_BIRRAS_TABLE = "CREATE TABLE " + TABLE_BIRRAS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_NOMBRE + " TEXT,"
                + COLUMN_TIPO + " TEXT,"
                + COLUMN_NACIONALIDAD + " TEXT,"
                + COLUMN_IBU + " TEXT,"
                + COLUMN_ALCOHOL + " TEXT,"
                + COLUMN_DESCRIPCION + " TEXT" + ")";
        String SELECT_BIRRAS = "SELECT * FROM " + TABLE_BIRRAS;

    }
    private SqliteManager(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    public static SqliteManager getBdManager(Context context) {
        if (SqliteManager.bdManager == null) {
            SqliteManager.bdManager = new SqliteManager(context);
        }
        return SqliteManager.bdManager;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQLQueries.CREATE_BIRRAS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        //db.execSQL("DROP TABLE IF EXISTS " + TABLE_BIRRAS);
        //onCreate(db);
    }

    public void addBirra(Birra birra) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE, birra.getNombre());
        values.put(COLUMN_TIPO, birra.getTipo());
        values.put(COLUMN_NACIONALIDAD, birra.getNacionalidad());
        values.put(COLUMN_IBU, birra.getIbu());
        values.put(COLUMN_ALCOHOL, birra.getAlcohol());
        values.put(COLUMN_DESCRIPCION, birra.getDescripcion());
        long newId = db.insert(TABLE_BIRRAS, null, values);
        birra.setId(newId);
        db.close();
    }

    public List<Birra> getAllBirras() {
        List<Birra> birrasList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(SQLQueries.SELECT_BIRRAS, null);

    if (cursor.moveToFirst()) {
        do {
            Birra birra = new Birra(cursor.getLong(0), cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getString(4), cursor.getString(5), cursor.getString(6));
            birrasList.add(birra);
        } while (cursor.moveToNext());
    }

    cursor.close();
    return birrasList;
    }

    public Birra getBirra(long id) {
        Birra returnBirra = null;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_BIRRAS, new String[]{COLUMN_ID, COLUMN_NOMBRE, COLUMN_TIPO, COLUMN_NACIONALIDAD, COLUMN_IBU, COLUMN_ALCOHOL, COLUMN_DESCRIPCION},
                COLUMN_ID + "=?", new String[]{String.valueOf(id)}, null, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            returnBirra = new Birra(cursor.getLong(0), cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getString(4), cursor.getString(5), cursor.getString(6));
        }
        cursor.close();
        return returnBirra;
    }

    public long updateBirra(Birra birra) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE, birra.getNombre());
        values.put(COLUMN_TIPO, birra.getTipo());
        values.put(COLUMN_NACIONALIDAD, birra.getNacionalidad());
        values.put(COLUMN_IBU, birra.getIbu());
        values.put(COLUMN_ALCOHOL, birra.getAlcohol());
        values.put(COLUMN_DESCRIPCION, birra.getDescripcion());

        return db.update(TABLE_BIRRAS, values, COLUMN_ID + " = ?",
                new String[]{String.valueOf(birra.getId())});
    }

    public void deleteBirra(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_BIRRAS, COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)});
        db.close();
    }

    public void truncateBirras() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE_BIRRAS);
    }
}
