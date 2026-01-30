package unc.edu.pe.appguiaturismo.Adapters;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.ArrayList;
import unc.edu.pe.appguiaturismo.Fragments.DetalleLugarFragment;
import unc.edu.pe.appguiaturismo.Model.Lugar;
import unc.edu.pe.appguiaturismo.R;

public class LugarAdapter extends RecyclerView.Adapter<LugarAdapter.ViewHolder> {

    private ArrayList<Lugar> listaLugares;

    public LugarAdapter(ArrayList<Lugar> listaLugares) {
        this.listaLugares = listaLugares;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_lugar, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Lugar lugar = listaLugares.get(position);
        holder.nombre.setText(lugar.getNombre());
        holder.descripcion.setText(lugar.getDescripcion());

        // Carga de imagen principal
        if (lugar.getImagenes() != null && !lugar.getImagenes().isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(lugar.getImagenes().get(0))
                    .into(holder.imagen);
        }

        // Lógica visual del corazón
        actualizarIconoFavorito(holder.btnFavorito, lugar.isEsFavorito());

        // Clic en el corazón
        holder.btnFavorito.setOnClickListener(v -> {
            lugar.setEsFavorito(!lugar.isEsFavorito());
            actualizarIconoFavorito(holder.btnFavorito, lugar.isEsFavorito());
        });

        // Clic en la tarjeta para ir al Detalle (Carrusel)
        holder.itemView.setOnClickListener(v -> {
            AppCompatActivity activity = getActivity(v.getContext());
            if (activity != null) {
                DetalleLugarFragment fragment = DetalleLugarFragment.newInstance(lugar);
                activity.getSupportFragmentManager().beginTransaction()
                        .setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right)
                        .replace(R.id.fragment_container, fragment)
                        .addToBackStack(null)
                        .commit();
            }
        });
    }

    private void actualizarIconoFavorito(ImageButton btn, boolean esFavorito) {
        if (esFavorito) {
            btn.setImageResource(R.drawable.ic_favorite);
        } else {
            btn.setImageResource(R.drawable.ic_favorite_border);
        }
    }

    private AppCompatActivity getActivity(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof AppCompatActivity) return (AppCompatActivity) context;
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    @Override
    public int getItemCount() { return listaLugares.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imagen;
        TextView nombre, descripcion;
        ImageButton btnFavorito;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imagen = itemView.findViewById(R.id.item_lugar_imagen);
            nombre = itemView.findViewById(R.id.item_lugar_nombre);
            descripcion = itemView.findViewById(R.id.item_lugar_descripcion);
            btnFavorito = itemView.findViewById(R.id.btn_favorito);
        }
    }
}
