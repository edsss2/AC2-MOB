package com.example.ac2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class TelaPrincipal extends AppCompatActivity {


    private FirebaseFirestore db;
    private EditText edtTitulo, edtAutor, edtAnoPublicacao;
    private RecyclerView recyclerLivros;
    private List<Livro> listaLivros = new ArrayList<>();
    private LivroAdapter adapter;
    private Livro livroEditando = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = FirebaseFirestore.getInstance();
        edtTitulo = findViewById(R.id.edtTitulo);
        edtAnoPublicacao = findViewById(R.id.edtAnoPublicacao);
        recyclerLivros = findViewById(R.id.recyclerLivros);
        recyclerLivros.setLayoutManager(new LinearLayoutManager(this));
        adapter = new LivroAdapter(listaLivros);
        recyclerLivros.setAdapter(adapter);
        findViewById(R.id.btnSalvarLivro).setOnClickListener(v -> salvarProduto());
        carregarLivros();
    }


    private void carregarLivros() {
        db.collection("produtos")
                .get()
                .addOnSuccessListener(query -> {
                    listaLivros.clear();
                    for (QueryDocumentSnapshot doc : query) {
                        Livro l = doc.toObject(Livro.class);
                        l.setId(doc.getId());
                        listaLivros.add(l);
                    }
                    adapter.notifyDataSetChanged();
                });
        adapter.setOnItemClickListener(livro -> {
            edtTitulo.setText(livro.getTitulo());
            edtAutor.setText(livro.getAutor());
            edtAnoPublicacao.setText(String.valueOf(livro.getAnoPublicacao()));
            livroEditando = livro;
            ((Button) findViewById(R.id.btnSalvarLivro)).setText("Atualizar livro");
        });
    }

    private void limparCampos() {
        edtTitulo.setText("");
        edtAutor.setText("");
        edtAnoPublicacao.setText("");
        livroEditando = null;
        ((Button) findViewById(R.id.btnSalvarLivro)).setText("Salvar Produto");
    }

    private void salvarProduto() {
        String titulo = edtTitulo.getText().toString();
        int anoPublicacao = Integer.parseInt(edtAnoPublicacao.getText().toString());
        if (livroEditando == null) {
            Livro l = new Livro(titulo, anoPublicacao);
            db.collection("livros")
                    .add(l)
                    .addOnSuccessListener(doc -> {
                        l.setId(doc.getId());
                        Toast.makeText(this, "Livro salvo!", Toast.LENGTH_SHORT).show();
                        limparCampos();
                        carregarLivros();
                    });
        } else {
            livroEditando.setTitulo(titulo);
            livroEditando.setAnoPublicacao(anoPublicacao);
            db.collection("livros").document(livroEditando.getId())
                    .set(livroEditando)
                    .addOnSuccessListener(aVoid -> {
                        Toast.makeText(this, "Livro atualizado!", Toast.LENGTH_SHORT).show();
                        limparCampos();
                        carregarLivros();
                    });
        }
    }


}