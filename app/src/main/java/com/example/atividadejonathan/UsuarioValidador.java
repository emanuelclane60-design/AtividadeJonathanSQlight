package com.example.atividadejonathan;

public final class UsuarioValidador {

    private static final String STATUS_PENDENTE = "Pendente";
    private static final String STATUS_NENHUMA_COR = "nenhuma cor escolhida";

    private UsuarioValidador() {
    }

    public static void validar(Usuario usuario) throws ValidacaoException {
        if (usuario == null) {
            throw new ValidacaoException("Dados do usuário não informados.");
        }
        validarCampo(usuario.getNome(), "Informe seu nome antes de salvar.");
        validarSelecao(usuario.getCor(), "Escolha uma cor antes de salvar.", STATUS_NENHUMA_COR);
        validarSelecao(usuario.getCidade(), "Escolha uma cidade antes de salvar.", null);
    }

    private static void validarCampo(String valor, String mensagemErro) throws ValidacaoException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new ValidacaoException(mensagemErro);
        }
    }

    private static void validarSelecao(String valor, String mensagemErro, String valorInvalidoExtra)
            throws ValidacaoException {
        validarCampo(valor, mensagemErro);
        String limpo = valor.trim();
        if (limpo.equalsIgnoreCase(STATUS_PENDENTE)
                || (valorInvalidoExtra != null && limpo.equalsIgnoreCase(valorInvalidoExtra))) {
            throw new ValidacaoException(mensagemErro);
        }
    }
}
