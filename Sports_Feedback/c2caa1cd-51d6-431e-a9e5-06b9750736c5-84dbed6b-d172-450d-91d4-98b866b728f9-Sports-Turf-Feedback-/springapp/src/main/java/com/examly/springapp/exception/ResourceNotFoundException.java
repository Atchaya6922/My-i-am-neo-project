// package com.examly.springapp.exception;

// public class ResourceNotFoundException extends RuntimeException {

//     private static final long serialVersionUID = 1L;

//     public ResourceNotFoundException(String message) {
//         super(message);
//     }
// }
package com.examly.springapp.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
