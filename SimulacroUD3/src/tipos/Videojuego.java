package tipos;

// 1
public class Videojuego {

    private final String codigo;
    private String titulo;
    private Integer minutosJugados;
    private Boolean completado;

    public Videojuego(String codigo, String titulo, Integer minutosJugados, Boolean completado) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.minutosJugados = minutosJugados;
        this.completado = completado;
    }

    public Videojuego(String codigo, String titulo) {
        this(codigo, titulo, 0, false);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getMinutosJugados() {
        return minutosJugados;
    }

    public void setMinutosJugados(Integer minutosJugados) {
        this.minutosJugados = minutosJugados;
    }

    public Boolean getCompletado() {
        return completado;
    }

    public void setCompletado(Boolean completado) {
        this.completado = completado;
    }

    public void jugar(Integer minutos) {
        if (minutos > 0 && !completado) {
            setMinutosJugados(getMinutosJugados() + minutos);
        }
    }

    public void completar() {
        setCompletado(true);
    }

    public Double getHorasJugadas() {
        return getMinutosJugados() / 60.;
    }

    @Override
    public String toString() {
        return "Videojuego [codigo=" + codigo + ", titulo=" + titulo + ", minutosJugados=" + minutosJugados
                + ", completado=" + completado + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((codigo == null) ? 0 : codigo.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Videojuego other = (Videojuego) obj;
        if (codigo == null) {
            if (other.codigo != null)
                return false;
        } else if (!codigo.equals(other.codigo))
            return false;
        return true;
    }
}
