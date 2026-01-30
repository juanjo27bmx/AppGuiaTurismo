package unc.edu.pe.appguiaturismo.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import unc.edu.pe.appguiaturismo.Model.Evento;
import unc.edu.pe.appguiaturismo.R;

public class EventoAdapter extends RecyclerView.Adapter<EventoAdapter.ViewHolder> {

    private ArrayList<Evento> listaEventos;

    public EventoAdapter(ArrayList<Evento> listaEventos) {
        this.listaEventos = listaEventos;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_evento, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Evento evento = listaEventos.get(position);

        holder.tvTitulo.setText(evento.getTitulo());
        holder.tvLugar.setText(evento.getLugar());
        holder.tvHora.setText(evento.getHora());
        holder.tvDia.setText(evento.getDia());
        holder.tvMes.setText(evento.getMes());
    }

    @Override
    public int getItemCount() {
        return listaEventos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitulo, tvLugar, tvHora, tvDia, tvMes;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitulo = itemView.findViewById(R.id.tv_evento_titulo);
            tvLugar = itemView.findViewById(R.id.tv_evento_lugar);
            tvHora = itemView.findViewById(R.id.tv_evento_hora);
            tvDia = itemView.findViewById(R.id.tv_evento_dia);
            tvMes = itemView.findViewById(R.id.tv_evento_mes);
        }
    }
}