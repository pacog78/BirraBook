package pacogonzalez.birrabook.activities;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

import pacogonzalez.birrabook.R;
import pacogonzalez.birrabook.db.SqliteManager;
import pacogonzalez.birrabook.model.Birra;

public class MainActivity extends AppCompatActivity {

    private SqliteManager db;
    private ArrayAdapter<Birra> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = SqliteManager.getBdManager(this);

        ListView lvBirras = findViewById(R.id.lvBirras);
        lvBirras.setEmptyView(findViewById(R.id.tvVacio));

        lvBirras.setOnItemClickListener((parent, view, position, id) -> {
            Birra birraSeleccionada = (Birra) parent.getItemAtPosition(position);

            Intent intent = new Intent(MainActivity.this, DetalleBirraActivity.class);
            intent.putExtra("BIRRA_ID", birraSeleccionada.getId());
            startActivity(intent);
        });


        adapter = new ArrayAdapter<Birra>(this,
                android.R.layout.simple_list_item_2,
                android.R.id.text1,
                new ArrayList<>()) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                Birra birra = getItem(position);

                TextView text1 = view.findViewById(android.R.id.text1);
                TextView text2 = view.findViewById(android.R.id.text2);
                text1.setText(birra.getNombre());
                text2.setText(birra.getTipo() + " " + birra.getNacionalidad());

                return view;
            }

        };

        lvBirras.setAdapter(adapter);
        insertarDatosDePrueba();
    }

    private void cargarBirras() {
        List<Birra> birras = db.getAllBirras();
        adapter.clear();
        adapter.addAll(birras);
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarBirras();
    }

    private void insertarDatosDePrueba() {

        //db.truncateBirras();

        if (db.getAllBirras().isEmpty()) {
            db.addBirra(new Birra(0, "Pilsner Urquell", "Lager", "Checa", "40", "4,4%", "Cerveza Checa"));
            db.addBirra(new Birra(0, "Guinness", "Stout", "Irlandesa", "40", "4,2%", "Cerveza Irlandesa"));
            db.addBirra(new Birra(0, "Budweiser", "American Lager", "Estadounidense", "12", "5%", "Cerveza Estadounidense"));
            db.addBirra(new Birra(0, "Bitburger", "Pils", "Alemana", "17", "4,8%", "Cerveza Alemana"));
        }
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

           if (id == R.id.action_acerca_de) {
               DialogoAcercaDe();
               return true;
           } else if (id == R.id.action_anadir) {
               //Para abrir la pantalla de Añadir Birra
               Intent intent = new Intent(this, AnadirBirraActivity.class);
               startActivity(intent);
               return true;
           } else {
               return super.onOptionsItemSelected(item);
           }
    }
    public void DialogoAcercaDe() {
        // 1\. Obtener el inflador de layouts de la actividad
        LayoutInflater inflater = getLayoutInflater();

        // 2\. Inflar la vista del XML personalizado (sin adjuntarla a un contenedor padre)
        View customView = inflater.inflate(R.layout.dialogo_acerca_de, null);

        // 3\. Crear el constructor del AlertDialog y asignar la vista personalizada
        AlertDialog.Builder builder = new AlertDialog.Builder(this); builder.setView(customView);

        // Inyecta el layout personalizado [1] // 4\. (Opcional) Configurar botones del diálogo
        builder.setPositiveButton("Cerrar", (dialog, which) -> { dialog.dismiss(); });

        // 5\. Crear y mostrar el cuadro de diálogo

        AlertDialog dialog = builder.create(); dialog.show();
    }
}