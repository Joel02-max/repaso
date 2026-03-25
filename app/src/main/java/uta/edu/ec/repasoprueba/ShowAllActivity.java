package uta.edu.ec.repasoprueba;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import uta.edu.ec.repasoprueba.database.AdminSQLiteOpenHelper;

public class ShowAllActivity extends AppCompatActivity {
    private ListView lv_contacts;;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show_all);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //enlazamos la lista y llamamos al metodo
        lv_contacts = findViewById(R.id.lv_contacts);
        cargarDatos();

        //Evento para volver al main clic en la lista

        lv_contacts.setOnItemClickListener((adapterView, view, position, id) -> {
            String itemSeleccionado = (String) lv_contacts.getItemAtPosition(position);

            //Toast.makeText(ShowAllActivity.this, "Seleccionado: " + itemSeleccionado, Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private void cargarDatos() {
        //conexion a la Bd

        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this,"Administracion",
                null,1);
        SQLiteDatabase db = admin.getReadableDatabase();

        //array para guardar los datos
        ArrayList<String> informacion = new ArrayList<>();

        //recorremos la tabla
        Cursor fila = db.rawQuery("Select * from Contacts",null);
        //sacamos los datos por colunma
        if (fila.moveToFirst()){
            do{
                int id = fila.getInt(0);
                String nombre = fila.getString(1);
                int edad = fila.getInt(2);

                informacion.add(" " + id + "   " + nombre + "   " + edad + "años");

            }while (fila.moveToNext());
        }
        db.close();

        //puente array y lista
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, informacion);
        lv_contacts.setAdapter(adapter);

    }

}