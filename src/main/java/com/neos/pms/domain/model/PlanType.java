package com.neos.pms.domain.model;

// Enum para representar los diferentes tipos de planes disponibles.
// Esto centraliza los planes y evita errores de tipo al referenciarlos.
public enum PlanType {
  BASIC,
  PREMIUM,
  ENTERPRISE;

  // Método para obtener los campos accesibles para cada plan.
  // Simula la lógica de negocio para la visibilidad de datos.
  public String[] getAccessibleFields() {
    return switch (this) {
      case BASIC -> new String[] { "id", "name", "email" };
      case PREMIUM -> new String[] { "id", "name", "email", "phone", "address" };
      case ENTERPRISE -> new String[] { "id", "name", "email", "phone", "address", "companyId", "employeeCount" };
    };
  }

  // Método para obtener las funcionalidades disponibles para cada plan.
  // Simula las características a las que un usuario tiene acceso.
  public String[] getAvailableFeatures() {
    return switch (this) {
      case BASIC -> new String[] { "Ver perfil básico", "Enviar mensajes limitados" };
      case PREMIUM -> new String[] { "Ver perfil avanzado", "Mensajes ilimitados", "Soporte prioritario" };
      case ENTERPRISE -> new String[] { "Ver perfil avanzado", "Mensajes ilimitados", "Soporte 24/7",
          "Analíticas avanzadas", "Integraciones personalizadas" };
    };
  }
}
