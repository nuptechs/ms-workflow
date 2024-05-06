package dominio.arquetipo.services.jobs.exemplo1;

import cloudsupport.services.jobs.BaseJob;
import cloudsupport.services.jobs.Job;
import cloudsupport.services.jobs.JobParams;
import cloudsupport.services.jobs.RepeatStatus;

import javax.inject.Inject;

/**
 * <p>Exemplo de processo simples, iterado, e com recebimento de parâmetros.</p>
 *
 * <p>A iteração pode ser multithread, então cuidado com variáveis de classe.</p>
 */
@Job
public class Exemplo1Job extends BaseJob {

    @Inject
    private Exemplo1Service service;

    @Override
    protected RepeatStatus execute(JobParams parameters, long sequence) {

        // Para o processo após 10 iteracoes
        if (sequence > 10) {
            return RepeatStatus.FINISHED;
        }
        else {
            // Executa a lógica de negócio
            service.processar(parameters.getParamList(), sequence);

            return RepeatStatus.CONTINUABLE;
        }
    }
}
