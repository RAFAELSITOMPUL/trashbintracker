package com.rafael.trashbintracker.database;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.rafael.trashbintracker.dao.BinDao;
import com.rafael.trashbintracker.dao.ChatDao;
import com.rafael.trashbintracker.dao.PickupLogDao;
import com.rafael.trashbintracker.dao.ReportDao;
import com.rafael.trashbintracker.model.Bin;
import com.rafael.trashbintracker.model.ChatMessage;
import com.rafael.trashbintracker.model.PickupLog;
import com.rafael.trashbintracker.model.Report;
import com.rafael.trashbintracker.utils.Constants;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Bin.class, Report.class, PickupLog.class, ChatMessage.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract BinDao binDao();
    public abstract ReportDao reportDao();
    public abstract PickupLogDao pickupLogDao();
    public abstract ChatDao chatDao();

    private static volatile AppDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "trashbin_database")
                            .addCallback(sRoomDatabaseCallback)
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    private static final RoomDatabase.Callback sRoomDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);

            databaseWriteExecutor.execute(() -> {
                BinDao binDao = INSTANCE.binDao();
                PickupLogDao logDao = INSTANCE.pickupLogDao();
                
                // Menambahkan data awal tempat sampah
                binDao.insert(new Bin("101", Constants.BIN_TYPE_ORGANIC, "Area Taman Kota - Utara"));
                binDao.insert(new Bin("102", Constants.BIN_TYPE_INORGANIC, "Area Taman Kota - Selatan"));
                binDao.insert(new Bin("201", Constants.BIN_TYPE_HAZARDOUS, "RSUD Melati - Lobby Utama"));
                binDao.insert(new Bin("301", Constants.BIN_TYPE_ORGANIC, "Pasar Sentral - Blok A"));
                binDao.insert(new Bin("302", Constants.BIN_TYPE_INORGANIC, "Pasar Sentral - Parkir Timur"));

                // Menambahkan data awal log pickup
                logDao.insert(new PickupLog(1, "24 Okt 2023, 08:30", "Budi Petugas"));
                logDao.insert(new PickupLog(2, "24 Okt 2023, 09:15", "Rina Petugas"));
                logDao.insert(new PickupLog(3, "23 Okt 2023, 14:00", "Budi Petugas"));
                logDao.insert(new PickupLog(4, "23 Okt 2023, 11:45", "Rina Petugas"));
            });
        }
    };
}
