package industria;

public class App {

	public static void main(String[] args) {
		MaquinaCorte mc = new MaquinaCorte();
		
		mc.setNome("Cortadora CNC 01");
		mc.setSetor("Corte");
		mc.setStatus("Em operação");
		mc.setTipoCorte("Laser");
		
		System.out.println(" === Dados Máquina Corte === ");
		mc.exibirDados();
		
		MaquinaSolda ms = new MaquinaSolda();
		
		ms.setNome("Soldadora MIG 02");
		ms.setSetor("Soldagem");
		ms.setStatus("Disponivel"); 
		ms.setTipoSolda("MIG");
		
		System.out.println(" === Dados Máquina Solda === ");
		ms.exibirDados();
	}
	

}
