from django.shortcuts import render
from rest_framework.decorators import (api_view, authentication_classes, permission_classes)
from rest_framework.authentication import BasicAuthentication
from rest_framework.permissions import IsAuthenticated
from rest_framework.response import Response

# Create your views here.
from django.http import JsonResponse

@api_view(['GET'])
@authentication_classes([BasicAuthentication])
@permission_classes([IsAuthenticated])
def listar_productos(request):
    productos = [
        {
            "id" : 1,
            "nombre" : "Lisoform",
            "precio" : 4500,
            "stock" : 10
        },
        {
            "id" : 2,
            "nombre" : "Coca-Cola Zero 3L",
            "precio" : 2090,
            "stock" : 100
        },
        {
            "id" : 3,
            "nombre" : "Detergente Drive 5K",
            "precio" : 9500,
            "stock" : 50
        },
        {
            "id" : 4,
            "nombre" : "Espagueti 5 Carozzi",
            "precio" : 1090,
            "stock" : 100
        }
    ]

    return Response(productos)