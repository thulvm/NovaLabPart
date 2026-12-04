package lab.core.service;

/** In-app notifications only, never e-mail. CG1 registers the real implementation. */
public interface NotificationService {

    void notify(String userId, String sourceCode, String title, String link) throws Exception;
}
