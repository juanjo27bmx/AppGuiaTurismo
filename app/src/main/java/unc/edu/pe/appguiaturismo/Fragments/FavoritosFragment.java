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
import unc.edu.pe.appguiaturismo.Adapters.LugarAdapter;
import unc.edu.pe.appguiaturismo.Model.Lugar;
import unc.edu.pe.appguiaturismo.R;
import unc.edu.pe.appguiaturismo.ViewModel.LugarViewModel;

public class FavoritosFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favoritos, container, false);

        RecyclerView rv = view.findViewById(R.id.rv_favoritos);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        // Obtenemos todos los lugares del ViewModel
        LugarViewModel vm = new LugarViewModel(getContext());
        ArrayList<Lugar> todosLosLugares = vm.listarLugares();


        ArrayList<Lugar> listaFiltrada = new ArrayList<>();
        for (Lugar l : todosLosLugares) {
            if (l.isEsFavorito()) {
                listaFiltrada.add(l);
            }
        }

        LugarAdapter adapter = new LugarAdapter(listaFiltrada);
        rv.setAdapter(adapter);

        return view;
    }
}