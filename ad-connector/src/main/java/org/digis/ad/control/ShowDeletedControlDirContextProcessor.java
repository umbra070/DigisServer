package org.digis.ad.control;

import org.springframework.ldap.control.AbstractRequestControlDirContextProcessor;

import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.ldap.BasicControl;
import javax.naming.ldap.Control;

public class ShowDeletedControlDirContextProcessor extends AbstractRequestControlDirContextProcessor {

    private static final String SHOW_DELETED_OID = "1.2.840.113556.1.3.317";

    @Override
    public Control createRequestControl() {
        return new BasicControl(SHOW_DELETED_OID, true, null);
    }

    @Override
    public void postProcess(DirContext dirContext) throws NamingException {

    }
}
