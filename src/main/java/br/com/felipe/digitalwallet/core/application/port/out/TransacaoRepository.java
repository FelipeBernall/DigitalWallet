package br.com.felipe.digitalwallet.core.application.port.out;

import br.com.felipe.digitalwallet.core.domain.entity.Transacao;

import java.util.List;

public interface TransacaoRepository {

    Transacao save(Transacao transacao);

    List<Transacao> findByContaId(Long contaId);
}