package uta.edu.ec.repasoprueba;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import uta.edu.ec.repasoprueba.database.AdminSQLiteOpenHelper;

public class MainActivity extends AppCompatActivity {

    private EditText et_code, et_name, et_age;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;


        });

        //enlace de las variables con xml
        et_code = findViewById(R.id.et_code);
        et_name = findViewById(R.id.et_name);
        et_age = findViewById(R.id.et_age);

    }

    // metodo registro BTN guardar
    public void registrarContacto(View v){
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this, "Administracion", null, 1);
        SQLiteDatabase db = admin.getWritableDatabase(); // Abrir en modo escritura

        //obtenemos los txt de los campos
        //String code = et_code.getText().toString();
        String name = et_name.getText().toString();
        String ageStr = et_age.getText().toString();

        //validacion de campos
        if(!name.isEmpty() && !ageStr.isEmpty()){
//!code.isEmpty() &&
            //mapeo de datos
            ContentValues registro = new ContentValues();
            //columna y valor
           // registro.put("code", code);
            registro.put("name", name);
            registro.put("age", Integer.parseInt(ageStr));

            //insercion de datos tabla Contacts
            db.insert("Contacts", null, registro);
            db.close(); //cerrar la conexion

            //limpiar los campos y guarda el usuario
            et_code.setText("");
            et_name.setText("");
            et_age.setText("");
            Toast.makeText(this, "Guardado con éxito", Toast.LENGTH_SHORT).show();

        }else{
            Toast.makeText(this, "Llenar todos los campos", Toast.LENGTH_SHORT).show();

        }
    }

    //Metodo para cambio de pantalla
    public void irALista(View view) {
        Intent i = new Intent(this, ShowAllActivity.class);
        startActivity(i);

    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // inflamos el menu
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    // Metodo para buscar un contacto por su codigo (Consultar)
    public void buscarContacto(View v) {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this, "Administracion", null, 1);
        SQLiteDatabase db = admin.getReadableDatabase(); // Abrir en modo lectura

        // Obtenemos el codigo para la busqueda
        String code = et_code.getText().toString();

        if (!code.isEmpty()) {
            // Cursor para realizar la consulta select
            android.database.Cursor fila = db.rawQuery("SELECT name, age FROM Contacts WHERE code =" + code, null);

            if (fila.moveToFirst()) {
                // Si lo encuentra, asignamos los valores a los EditText
                et_name.setText(fila.getString(0));
                et_age.setText(fila.getString(1));
                db.close();
            } else {
                // Si no existe el registro
                Toast.makeText(this, "No existe el contacto con ese código", Toast.LENGTH_SHORT).show();
                db.close();
            }
        } else {
            Toast.makeText(this, "Debes introducir el código para buscar", Toast.LENGTH_SHORT).show();
        }
    }

    // Metodo para eliminar un contacto (Borrar)
    public void eliminarContacto(View v) {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this, "Administracion", null, 1);
        SQLiteDatabase db = admin.getWritableDatabase(); // Abrir en modo escritura

        // Obtenemos el codigo para borrar
        String code = et_code.getText().toString();

        if (!code.isEmpty()) {
            // Borramos y obtenemos la cantidad de filas eliminadas
            int cant = db.delete("Contacts", "code=" + code, null);
            db.close();

            // Limpiamos los campos
            et_code.setText("");
            et_name.setText("");
            et_age.setText("");

            if (cant == 1) {
                Toast.makeText(this, "Contacto eliminado con éxito", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "No existe el contacto con ese código", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Debes introducir el código para eliminar", Toast.LENGTH_SHORT).show();
        }
    }

    // Metodo para modificar un contacto (Actualizar)
    public void modificarContacto(View v) {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this, "Administracion", null, 1);
        SQLiteDatabase db = admin.getWritableDatabase(); // Abrir en modo escritura

        // Obtenemos los nuevos datos
        String code = et_code.getText().toString();
        String name = et_name.getText().toString();
        String ageStr = et_age.getText().toString();

        if (!code.isEmpty() && !name.isEmpty() && !ageStr.isEmpty()) {
            // Mapeo de los nuevos datos
            ContentValues registro = new ContentValues();
            registro.put("name", name);
            registro.put("age", Integer.parseInt(ageStr));

            // Actualizamos y obtenemos la cantidad de filas modificadas
            int cant = db.update("Contacts", registro, "code=" + code, null);
            db.close();

            if (cant == 1) {
                Toast.makeText(this, "Contacto modificado con éxito", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "No existe el contacto con ese código", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Debes llenar todos los campos para modificar", Toast.LENGTH_SHORT).show();
        }
    }

}