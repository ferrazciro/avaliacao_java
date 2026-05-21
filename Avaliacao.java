void main(){
    int totalDefeitos = 0;
    int lotesAnalisados = 0;
    int defeitosNoLote = 0;        
                                          
    while (defeitosNoLote >= 0) {
        defeitosNoLote = Integer.parseInt(IO.readln("Informe a quantidade de peças defeituosas do lote: "));
        if (defeitosNoLote >= 0) {
            totalDefeitos = totalDefeitos + defeitosNoLote;
            lotesAnalisados++;              
        }
}                            
if (lotesAnalisados == 0) {
    IO.println("Aviso: Não foi analisado nenhum lote válido antes do programa encerrar.");
} else {                                           
    double mediaDefeitos = (double) totalDefeitos / lotesAnalisados;
                                                                    
    IO.println("Total de lotes analisados: " + lotesAnalisados);
    IO.println("Total de peças defeituosas: " + totalDefeitos);
    IO.println("Média de defeitos por lote: " + mediaDefeitos);
                                                                                                            
                                                                                                                    
     if (mediaDefeitos <= 2.0) {
        IO.println("Máquina Regulada (Excelente)");
    } 
    else if (mediaDefeitos > 2.0 && mediaDefeitos <= 5.0) {
        IO.println("Alerta: Necessita de Manutenção Preventiva");
    } 
    else {
        IO.println("Paragem Crítica: Máquina Danificada");
        }
    }
}