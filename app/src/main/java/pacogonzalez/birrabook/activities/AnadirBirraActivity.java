package pacogonzalez.birrabook.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import pacogonzalez.birrabook.R;
import pacogonzalez.birrabook.db.SqliteManager;
import pacogonzalez.birrabook.model.Birra;

public class AnadirBirraActivity extends AppCompatActivity {
    private EditText etNombre, etTipo, etNacionalidad, etIbu, etAlcohol, etDescripcion;
    private Button btnGuardar;
    private SqliteManager dbManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_anadir_birra);

        etNombre = findViewById(R.id.etNombre);
        etTipo = findViewById(R.id.etTipo);
        etNacionalidad = findViewById(R.id.etNacionalidad);
        etIbu = findViewById(R.id.etIbu);
        etAlcohol = findViewById(R.id.etAlcohol);
        etDescripcion = findViewById(R.id.etDescripcion);
        btnGuardar = findViewById(R.id.btnGuardar);

        dbManager = SqliteManager.getBdManager(this);
        btnGuardar.setOnClickListener(v -> guardarBirra());
    }

    private void guardarBirra() {
        String nombre = etNombre.getText().toString().trim();
        String tipo = etTipo.getText().toString().trim();
        String nacionalidad = etNacionalidad.getText().toString().trim();
        String ibu = etIbu.getText().toString().trim();
        String alcohol = etAlcohol.getText().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();


        if (TextUtils.isEmpty(nombre)) {
            etNombre.setError("Por favor, introduce un nombre");
            etNombre.requestFocus(); return;
        }

        Birra nuevaBirra = new Birra(0, nombre, tipo, nacionalidad, ibu, alcohol, descripcion);

        dbManager.addBirra(nuevaBirra);
        Toast.makeText(this, "Birra añadida correctamente", Toast.LENGTH_SHORT).show();

        finish();
    }
}