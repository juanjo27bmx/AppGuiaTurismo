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

import unc.edu.pe.appguiaturismo.Adapters.LugarAdapter;
import unc.edu.pe.appguiaturismo.R;
import unc.edu.pe.appguiaturismo.ViewModel.LugarViewModel;

public class LugaresFragment extends Fragment {
    private RecyclerView recyclerView;
    private LugarAdapter adapter;
    private LugarViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_lugares, container, false);


        recyclerView = view.findViewById(R.id.rv_lugares);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        viewModel = new LugarViewModel(getContext());
        adapter = new LugarAdapter(viewModel.listarLugares());
        recyclerView.setAdapter(adapter);

        return view;
    }
}
