package uta.edu.ec.repasoprueba;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    //variable globale
    private EditText et_user, et_pass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //enlazamos los is y xml
        et_user = findViewById(R.id.et_user);
        et_pass = findViewById(R.id.et_pass);

    }

    public void Ingresar(View view) {
        String usuario = et_user.getText().toString();
        String clave = et_pass.getText().toString();

        //Validación de seguridad para el administrador
        if (usuario.equals("admin") && clave.equals("admin")) {
            // Si es correcto, creamos el Intent para ir al MainActivity
            Intent i = new Intent(this, MainActivity.class);
            startActivity(i);

            // Mensaje de éxito
            Toast.makeText(this, "Bienvenido Administrador", Toast.LENGTH_SHORT).show();

            // Cerramos el login para que no se pueda volver atrás
            finish();
        } else {
            // Si es incorrecto, mostramos error
            Toast.makeText(this, "Acceso denegado: Usuario o clave incorrectos", Toast.LENGTH_SHORT).show();

            // Opcional: Limpiar campos si falla
            et_user.setText("");
            et_pass.setText("");
        }
    }
}