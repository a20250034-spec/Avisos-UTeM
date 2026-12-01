from django.http import JsonResponse
from django.utils import timezone

from .models import Aviso


def lista_avisos(request):
    """GET /api/avisos/ -> lista de avisos en JSON para la app móvil.

    La app nunca toca la base de datos: solo pide esta URL y recibe JSON.
    """
    datos = [
        {
            "id": aviso.id,
            "titulo": aviso.titulo,
            "mensaje": aviso.mensaje,
            "fecha": timezone.localtime(aviso.fecha).strftime("%d/%m/%Y %H:%M"),
        }
        for aviso in Aviso.objects.all()
    ]
    return JsonResponse(datos, safe=False, json_dumps_params={"ensure_ascii": False})
