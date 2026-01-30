package unc.edu.pe.appguiaturismo.Fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import unc.edu.pe.appguiaturismo.Adapters.EventoAdapter;
import unc.edu.pe.appguiaturismo.Model.Evento;
import unc.edu.pe.appguiaturismo.R;

public class EventosFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_eventos, container, false);

        // Buscamos el RecyclerView del diseño
        RecyclerView rv = view.findViewById(R.id.rv_eventos);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        ArrayList<Evento> lista = new ArrayList<>();

        lista.add(new Evento("Bando de Carnaval", "Centro Histórico", "10:00 AM", "09", "FEB"));
        lista.add(new Evento("Presentación de Reinas", "Coliseo Gran Qhapaq Ñan", "08:00 PM", "14", "FEB"));
        lista.add(new Evento("Concurso de Patrullas", "Calles de Cajamarca", "10:00 AM", "22", "FEB"));
        lista.add(new Evento("Gran Corso de Carnaval", "Vía de Evitamiento", "11:00 AM", "24", "FEB"));
        lista.add(new Evento("Entierro del Ño Carnavalón", "Baños del Inca", "10:00 AM", "26", "FEB"));

        EventoAdapter adapter = new EventoAdapter(lista);
        rv.setAdapter(adapter);

        return view;
    }
}