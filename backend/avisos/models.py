from django.db import models


class Aviso(models.Model):
    """Un aviso que la app móvil muestra en su lista (ej. 'Clase cancelada')."""

    titulo = models.CharField(max_length=100)
    mensaje = models.TextField()
    fecha = models.DateTimeField(auto_now_add=True)

    class Meta:
        ordering = ["-fecha"]

    def __str__(self):
        return self.titulo
