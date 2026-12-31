package br.com.metadodia.app;

/** Superfície mínima de desenho: no Android é um Canvas; nos testes, Java2D. Tudo em pixels. */
public interface Pen {
    void rect(float x, float y, float w, float h, int argb);
    void text(String s, float x, float baseline, float size, int argb);
    float measure(String s, float size);
}
