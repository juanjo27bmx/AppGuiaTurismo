package unc.edu.pe.appguiaturismo.Fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.carousel.CarouselSnapHelper;

import unc.edu.pe.appguiaturismo.Adapters.CarouselAdapter;
import unc.edu.pe.appguiaturismo.Model.Lugar;
import unc.edu.pe.appguiaturismo.R;

public class DetalleLugarFragment extends Fragment {
    private Lugar lugar;

    /**
     * Método estático para crear una nueva instancia del fragmento
     * pasando el objeto Lugar como argumento serializable.
     */
    public static DetalleLugarFragment newInstance(Lugar lugar) {
        DetalleLugarFragment fragment = new DetalleLugarFragment();
        Bundle args = new Bundle();
        args.putSerializable("lugar", lugar); // Empaquetamos el objeto
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Recuperamos el objeto Lugar enviado desde el adaptador
        if (getArguments() != null) {
            lugar = (Lugar) getArguments().getSerializable("lugar");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_detalle_lugar, container, false);


        TextView tvTitulo = view.findViewById(R.id.detalle_titulo);
        TextView tvDescripcion = view.findViewById(R.id.detalle_descripcion);
        RecyclerView rvCarousel = view.findViewById(R.id.carousel_recycler_view);

        // Cargamos los datos del modelo en la interfaz
        if (lugar != null) {
            tvTitulo.setText(lugar.getNombre());
            tvDescripcion.setText(lugar.getDescripcion());

            // Configuración del Carrusel (RecyclerView)
            // Usamos CarouselLayoutManager para el efecto de Material 3
            rvCarousel.setLayoutManager(new CarouselLayoutManager());

            // SnapHelper ayuda a que las imágenes se "ajusten" al centro al deslizar
            CarouselSnapHelper snapHelper = new CarouselSnapHelper();
            snapHelper.attachToRecyclerView(rvCarousel);

            // Creamos y asignamos el adaptador para las imágenes
            CarouselAdapter adapter = new CarouselAdapter(lugar.getImagenes());
            rvCarousel.setAdapter(adapter);
        }

        return view;
    }
}
