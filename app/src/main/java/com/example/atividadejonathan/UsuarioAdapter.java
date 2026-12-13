package com.example.atividadejonathan;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class UsuarioAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final List<Usuario> usuarios = new ArrayList<>();

    public UsuarioAdapter(Context context) {
        this.inflater = LayoutInflater.from(context);
    }

    public void atualizarLista(List<Usuario> novaLista) {
        usuarios.clear();
        if (novaLista != null) {
            usuarios.addAll(novaLista);
        }
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return usuarios.size();
    }

    @Override
    public Usuario getItem(int position) {
        return usuarios.get(position);
    }

    @Override
    public long getItemId(int position) {
        return usuarios.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_usuario, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Usuario usuario = getItem(position);
        String texto = "Usuario: " + usuario.getNome()
                + ", Cor: " + usuario.getCor()
                + ", Cidade: " + usuario.getCidade();
        holder.txtResumoUsuario.setText(texto);

        return convertView;
    }

    private static class ViewHolder {
        final TextView txtResumoUsuario;

        ViewHolder(View itemView) {
            this.txtResumoUsuario = itemView.findViewById(R.id.txtResumoUsuario);
        }
    }
}
