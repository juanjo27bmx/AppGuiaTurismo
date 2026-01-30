package unc.edu.pe.appguiaturismo.ViewModel;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import unc.edu.pe.appguiaturismo.Model.Lugar;
import unc.edu.pe.appguiaturismo.R;

public class LugarViewModel {

    private static ArrayList<Lugar> listaLugares;

    public LugarViewModel(Context context) {
        if (listaLugares == null) {
            listaLugares = new ArrayList<>();
            cargarDatosCajamarca(context);
        }
    }

    private void cargarDatosCajamarca(Context context) {


        // 1. Cumbemayo
        listaLugares.add(new Lugar(
                1,
                context.getString(R.string.titulo_cumbemayo),
                context.getString(R.string.desc_cumbemayo),
                Arrays.asList(R.drawable.cumbe_img_1, R.drawable.cumbe_img_2, R.drawable.cumbe_img_3, R.drawable.cumbe_img_4, R.drawable.cumbe_img_5, R.drawable.cumbe_img_6)
        ));

        // 2. Ventanillas de Otuzco
        listaLugares.add(new Lugar(
                2,
                context.getString(R.string.titulo_otuzco),
                context.getString(R.string.desc_otuzco),
                Arrays.asList(R.drawable.ven_img_1, R.drawable.ven_img_2,R.drawable.ven_img_3,R.drawable.ven_img_4,R.drawable.ven_img_5,R.drawable.ven_img_6)
        ));

        // 3. Baños del Inca
        listaLugares.add(new Lugar(
                3,
                context.getString(R.string.titulo_banos),
                context.getString(R.string.desc_banos),
                Arrays.asList(R.drawable.ban_img_1, R.drawable.ban_img_2, R.drawable.ban_img_3,R.drawable.ban_img_4,R.drawable.ban_img_5,R.drawable.ban_img_6)
        ));

        // 4. Cuarto del Rescate
        listaLugares.add(new Lugar(
                4,
                context.getString(R.string.titulo_rescate),
                context.getString(R.string.desc_rescate),
                Arrays.asList(R.drawable.rescate_img_1,R.drawable.rescate_img_2,R.drawable.rescate_img_3,R.drawable.rescate_img_4,R.drawable.rescate_img_5,R.drawable.rescate_img_6)
        ));

        // 5. Santa Apolonia
        listaLugares.add(new Lugar(
                5,
                context.getString(R.string.titulo_apolonia),
                context.getString(R.string.desc_apolonia),
                Arrays.asList(R.drawable.san_img_1, R.drawable.san_img_2,R.drawable.san_img_3,R.drawable.san_img_4,R.drawable.san_img_5,R.drawable.san_img_6)
        ));

        // 6. Granja Porcón
        listaLugares.add(new Lugar(
                6,
                context.getString(R.string.titulo_porcon),
                context.getString(R.string.desc_porcon),
                Arrays.asList(R.drawable.gran_img_1,R.drawable.gran_img_2,R.drawable.gran_img_3,R.drawable.gran_img_4,R.drawable.gran_img_5,R.drawable.gran_img_6)
        ));

        // 7. Laguna San Nicolás
        listaLugares.add(new Lugar(
                7,
                context.getString(R.string.titulo_laguna),
                context.getString(R.string.desc_laguna),
                Arrays.asList(R.drawable.nicolas_img_1,R.drawable.nicolas_img_2,R.drawable.nicolas_img_3,R.drawable.nicolas_img_4,R.drawable.nicolas_img_5,R.drawable.nicolas_img_6)
        ));

        // 8. Kuntur Wasi
        listaLugares.add(new Lugar(
                8,
                context.getString(R.string.titulo_kuntur),
                context.getString(R.string.desc_kuntur),
                Arrays.asList(R.drawable.kun_img_1,R.drawable.kun_img_2,R.drawable.kun_img_3,R.drawable.kun_img_4,R.drawable.kun_img_5,R.drawable.kun_img_6)
        ));
    }

    public ArrayList<Lugar> listarLugares() {
        return listaLugares;
    }
}