package br.faseh.edaa.arvore;

/**
 * Classe que representa a árvore binária.
 */
public class ArvoreBinaria {

    private NoBinario raiz;

    // Método público
    public void inserir(NoBinario novoNo) {
        raiz = inserirRecursivo(raiz, novoNo);
    }

    // Método recursivo privado
    private NoBinario inserirRecursivo(NoBinario atual, NoBinario novoNo) {

        if (atual == null) {
            return novoNo;
        }

        if (novoNo.getNumero() < atual.getNumero()) {
            atual.setEsquerda(inserirRecursivo(atual.getEsquerda(), novoNo));
        } else if (novoNo.getNumero() > atual.getNumero()) {
            atual.setDireita(inserirRecursivo(atual.getDireita(), novoNo));
        }

        return atual;
    }

    // Percurso em ordem (para teste)
    public void emOrdem() {
        emOrdemRecursivo(raiz);
    }

    private void emOrdemRecursivo(NoBinario atual) {
        if (atual != null) {
            emOrdemRecursivo(atual.getEsquerda());
            System.out.print(atual.getNumero() + " ");
            emOrdemRecursivo(atual.getDireita());
        }
    }
}