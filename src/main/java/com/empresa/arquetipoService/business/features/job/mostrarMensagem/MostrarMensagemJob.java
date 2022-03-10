package com.empresa.arquetipoService.business.features.job.mostrarMensagem;

import com.cloudsupport.business.job.BaseJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.RepeatStatus;

@Job
public class MostrarMensagemJob extends BaseJob {

    private int count = 1;

    @Override
    protected RepeatStatus execute(String parameters) {

        synchronized (this) {
            logger.info("Mensagem " + count++);
        }
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }

        if (count > 6)
            return RepeatStatus.FINISHED;

        return RepeatStatus.CONTINUABLE;
    }
}
