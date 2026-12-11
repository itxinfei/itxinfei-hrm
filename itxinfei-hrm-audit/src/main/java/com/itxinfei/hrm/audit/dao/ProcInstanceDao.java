package com.itxinfei.hrm.audit.dao;

import com.itxinfei.hrm.audit.entity.ProcInstance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 * @author itxinfei
 */
public interface ProcInstanceDao extends JpaRepository<ProcInstance, String>,
		JpaSpecificationExecutor<ProcInstance> {
}
