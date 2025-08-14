package model;

public class Libros {
  private int isbm;
  private String titulo;
  private String autor;
  private String categoria;
  private String estado;

  //Constructor vacio.
  public Libros() {
  }

  //Constructor
  public Libros(int isbm, String titulo, String autor, String categoria, String estado) {
    this.isbm = isbm;
    this.titulo = titulo;
    this.autor = autor;
    this.categoria = categoria;
    this.estado = estado;
  }

  //Getters y Setters


  public int getIsbm() {
    return isbm;
  }

  public void setIsbm(int isbm) {
    this.isbm = isbm;
  }

  public String getTitulo() {
    return titulo;
  }

  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  public String getAutor() {
    return autor;
  }

  public void setAutor(String autor) {
    this.autor = autor;
  }

  public String getCategoria() {
    return categoria;
  }

  public void setCategoria(String categoria) {
    this.categoria = categoria;
  }

  public String getEstado() {
    return estado;
  }

  public void setEstado(String estado) {
    this.estado = estado;
  }








}
