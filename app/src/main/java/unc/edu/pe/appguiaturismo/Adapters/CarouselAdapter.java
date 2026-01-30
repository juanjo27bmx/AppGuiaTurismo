package unc.edu.pe.appguiaturismo.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

import unc.edu.pe.appguiaturismo.R;

public class CarouselAdapter extends RecyclerView.Adapter<CarouselAdapter.ViewHolder> {

    private List<Integer> listaImagenes;
    public CarouselAdapter(List<Integer> listaImagenes) {
        this.listaImagenes = listaImagenes;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_carousel, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        int resourceId = listaImagenes.get(position);
        Glide.with(holder.itemView.getContext())
                .load(resourceId)
                .centerCrop() // Asegura que la imagen llene el contenedor
                .into(holder.imageView);
    }

    @Override
    public int getItemCount() {
        return (listaImagenes!=null)?listaImagenes.size():0;
    }

    // Clase para mantener la referencia al ImageView del layout item_carousel
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.carousel_image_view);
        }
    }
}