package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    TextView idHello;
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
        idHello = findViewById(R.id.idHello);
        ClienteDAO clienteDAO = ClienteDAO.getInstance(getBaseContext());
        Cliente cliente = new Cliente("ana","Oliveira");
        clienteDAO.salvar(cliente);

// salva o segundo cliente
        cliente = new Cliente("beto","medeiros");
        clienteDAO.salvar(cliente);
// atribui valores ao cliente para ser pesquisado
        cliente = new Cliente("ana","Oliveira");
        cliente = clienteDAO.recuperarClienteNome(cliente);
// se não achar cliente == null
        if (cliente == null)
            idHello.setText("não achou");
        else
            idHello.setText("achou");
    }
}