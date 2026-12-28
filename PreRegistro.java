

public  abstract class PreRegistro
{
    private int protocoloDenuncia;
    private String tipoOcorrencia;
    private String localDenuncia;
    private String envolvidos;
    
 
    public int getProtocoloDenuncia(){
        return protocoloDenuncia;
    }
        public void setProtocoloDenuncia(int protocoloDenuncia)throws DadoInvalidoException{
           if(protocoloDenuncia <= 0){
               throw new DadoInvalidoException("O protocolo nao pode ser zero ou negativo");
            }
        this.protocoloDenuncia = protocoloDenuncia;
    }
    
      public String getTipoOcorrencia(){
        return tipoOcorrencia;
    }
    public void setTipoOcorrencia(String tipoOcorrencia)throws DadoInvalidoException{
         if (tipoOcorrencia == null || tipoOcorrencia.trim().isEmpty()){
            throw new DadoInvalidoException("Essa informacao nao pode ser nulo ou vazio");
        }
            this.tipoOcorrencia = tipoOcorrencia;
    }
    
}