package entities;

public class Transporte {
	
	private Float capacidadeKg;
	private Float velocidadeMedia;
	private Float taxa;
	private Float taxaPeso;
	
	
	Transporte(Float taxa, Float taxaPeso,Float capacidadeKg, Float VelocidadeMedia) {
		this.capacidadeKg = capacidadeKg;
		this.velocidadeMedia = VelocidadeMedia;
		this.taxa = taxa;
		this.taxaPeso = taxaPeso;
	}
	
	Transporte() {
		
	}
	
	public Float calcularFrete(Float distancia, Float peso) {
		return (distancia * taxa) + (peso * taxaPeso); 		
	}
	
	public Float calcularPrazo(Float distancia) {	
		return distancia / velocidadeMedia;
	}
		
	public Float getCapacidadeKg() {
		return capacidadeKg;
	}
	public void setCapacidadeKg(Float capacidadeKg) {
		this.capacidadeKg = capacidadeKg;
	}
	public Float getVelocidadeMedia() {
		return velocidadeMedia;
	}
	public void setVelocidadeMedia(Float velocidadeMedia) {
		this.velocidadeMedia = velocidadeMedia;
	}
	

	
	
	
}
