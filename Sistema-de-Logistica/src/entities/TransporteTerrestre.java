package entities;

public class TransporteTerrestre extends Transporte {
	
	private Integer numeroEixos;
	private String tipoCombustivel;
	
	TransporteTerrestre(Float taxaPeso,Float taxa, Float capacidadeKg, Float velocidadeMedia, Integer numeroEixos, String tipoCombustivel) {
		super(taxaPeso, taxa, capacidadeKg,velocidadeMedia);
		this.numeroEixos = numeroEixos; 
		this.tipoCombustivel = tipoCombustivel;
	}
	
	TransporteTerrestre() {
		
	}	
	
		
	public Integer getNumeroEixos() {
		return numeroEixos;
	}
	
	public void setNumeroEixos(Integer numeroEixos) {
		this.numeroEixos = numeroEixos;
	}
	public String getTipoCombustivel() {
		return tipoCombustivel;
	}
	public void setTipoCombustivel(String tipoCombustivel) {
		this.tipoCombustivel = tipoCombustivel;
	}
	

}
