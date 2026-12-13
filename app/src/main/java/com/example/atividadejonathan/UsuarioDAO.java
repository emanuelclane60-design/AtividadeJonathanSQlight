package com.example.atividadejonathan;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    private final BancoHelper bancoHelper;

    public UsuarioDAO(Context context) {
        this.bancoHelper = new BancoHelper(context.getApplicationContext());
    }

    public long adicionar(Usuario usuario) {
        SQLiteDatabase db = null;
        try {
            db = bancoHelper.getWritableDatabase();
            ContentValues valores = new ContentValues();
            valores.put(BancoHelper.COLUNA_NOME, usuario.getNome().trim());
            valores.put(BancoHelper.COLUNA_COR, usuario.getCor().trim());
            valores.put(BancoHelper.COLUNA_CIDADE, usuario.getCidade().trim());

            long idGerado = db.insert(BancoHelper.TABELA_USUARIOS, null, valores);
            if (idGerado != -1) {
                usuario.setId((int) idGerado);
            }
            return idGerado;
        } finally {
            if (db != null) {
                db.close();
            }
        }
    }

    public List<Usuario> listar() {
        List<Usuario> usuarios = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;
        try {
            db = bancoHelper.getReadableDatabase();
            String sql = "SELECT "
                    + BancoHelper.COLUNA_ID + ", "
                    + BancoHelper.COLUNA_NOME + ", "
                    + BancoHelper.COLUNA_COR + ", "
                    + BancoHelper.COLUNA_CIDADE
                    + " FROM " + BancoHelper.TABELA_USUARIOS
                    + " ORDER BY " + BancoHelper.COLUNA_ID + " DESC";
            cursor = db.rawQuery(sql, null);

            int idxId = cursor.getColumnIndexOrThrow(BancoHelper.COLUNA_ID);
            int idxNome = cursor.getColumnIndexOrThrow(BancoHelper.COLUNA_NOME);
            int idxCor = cursor.getColumnIndexOrThrow(BancoHelper.COLUNA_COR);
            int idxCidade = cursor.getColumnIndexOrThrow(BancoHelper.COLUNA_CIDADE);

            while (cursor.moveToNext()) {
                Usuario usuario = new Usuario(
                        cursor.getInt(idxId),
                        cursor.getString(idxNome),
                        cursor.getString(idxCor),
                        cursor.getString(idxCidade)
                );
                usuarios.add(usuario);
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            if (db != null) {
                db.close();
            }
        }
        return usuarios;
    }
}
