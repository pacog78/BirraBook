package pacogonzalez.birrabook.activities;

import android.app.AlertDialog;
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

public class DetalleBirraActivity extends AppCompatActivity {

    private EditText etNombre, etTipo, etNacionalidad, etIbu, etAlcohol, etDescripcion;
    private Button btnGuardarCambios, btnEliminar;
    private SqliteManager dbManager;
    private long birraId = -1;
    private Birra birraActual;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detalle_birra);

        etNombre = findViewById(R.id.etNombreDetalle);
        etTipo = findViewById(R.id.etTipoDetalle);
        etNacionalidad = findViewById(R.id.etNacionalidadDetalle);
        etIbu = findViewById(R.id.etIbuDetalle);
        etAlcohol = findViewById(R.id.etAlcoholDetalle);
        etDescripcion = findViewById(R.id.etDescripcionDetalle);
        btnGuardarCambios = findViewById(R.id.btnGuardarCambios);
        btnEliminar = findViewById(R.id.btnEliminar);

        dbManager = SqliteManager.getBdManager(this);

        if (getIntent() != null && getIntent().hasExtra("BIRRA_ID")) {
            birraId = getIntent().getLongExtra("BIRRA_ID", -1);
        }

        if (birraId != -1) {
            cargarDatosBirra();
        } else {
            Toast.makeText(this, "Error al cargar los detalles", Toast.LENGTH_SHORT).show();
            finish();
        }

        btnGuardarCambios.setOnClickListener(v -> actualizarBirra());
        btnEliminar.setOnClickListener(v -> confirmarEliminacion());

    }

    private void cargarDatosBirra() {
        birraActual = dbManager.getBirra(birraId);
        if (birraActual != null) {
            etNombre.setText(birraActual.getNombre());
            etTipo.setText(birraActual.getTipo());
            etNacionalidad.setText(birraActual.getNacionalidad());
            etIbu.setText(birraActual.getIbu());
            etAlcohol.setText(birraActual.getAlcohol());
            etDescripcion.setText(birraActual.getDescripcion());
        }
    }

    private void actualizarBirra() {
        String nombre = etNombre.getText().toString().trim();
        String tipo = etTipo.getText().toString().trim();
        String nacionalidad = etNacionalidad.getText().toString().trim();
        String ibu = etIbu.getText().toString().trim();
        String alcohol = etAlcohol.getText().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();

        if (TextUtils.isEmpty(nombre)) {
            etNombre.setError("El Nombre es obligatorio");
            etNombre.requestFocus();
            return;
        }

        birraActual.setNombre(nombre);
        birraActual.setTipo(tipo);
        birraActual.setNacionalidad(nacionalidad);
        birraActual.setIbu(ibu);
        birraActual.setAlcohol(alcohol);
        birraActual.setDescripcion(descripcion);
        int filasAfectadas = (int) dbManager.updateBirra(birraActual);

        if (filasAfectadas > 0) {
            Toast.makeText(this, "Birra actualizada correctamente", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error al actualizar", Toast.LENGTH_SHORT).show();
        }
    }

// EL SIGUIENTE CÓDIGO ESTÁ GENERADO CON AYUDA DE LA IA GEMINI (POR EXPERIMENTAR)
    private void confirmarEliminacion() {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar Birra")
                .setMessage("¿Estás seguro de que deseas eliminar " + birraActual.getNombre() + "?")
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    dbManager.deleteBirra(birraId);
                    Toast.makeText(DetalleBirraActivity.this, "Birra eliminada", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

}