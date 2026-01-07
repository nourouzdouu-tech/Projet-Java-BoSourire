package ma.Bosourire.dao.exceptions;


    /**
     * Exception personnalisée pour les erreurs liées aux DAO.
     */
    public class DaoException extends Exception {
        public DaoException() {
            super();
        }

        public DaoException(String message) {
            super(message);
        }

        public DaoException(String message, Throwable cause) {
            super(message, cause);
        }

        public DaoException(Throwable cause) {
            super(cause);
        }
    }


