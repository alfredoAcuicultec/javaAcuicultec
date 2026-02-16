#Reporte.py
import frappe
from frappe import _
from frappe.utils import getdate

def execute(filters=None):
    if not filters:
        filters = {}
    columns = get_columns()
    data = get_data(filters)
    chart = get_chart_data(data)
    return columns, data, None, chart

def get_columns():
    return [
        {"label": _("Incidencia"), "fieldname": "name", "fieldtype": "Link", "options": "Incidencia", "width": 90},
        {"label": _("Fecha"), "fieldname": "fecha", "fieldtype": "Date", "width": 100},
        {"label": _("Cliente"), "fieldname": "nombre_cliente", "fieldtype": "Data", "width": 200},
        {"label": _("Componente"), "fieldname": "componente", "fieldtype": "Data", "width": 140},
        {"label": _("Pieza cambiada"), "fieldname": "pieza_cambiada", "fieldtype": "Data", "width": 120},
    ]

def get_data(filters):
    conditions = get_conditions(filters)
    incidencias = frappe.get_all("Incidencia", fields=["name", "fecha", "nombre_cliente"], filters=conditions, order_by="fecha desc")
    data = []

    for inc in incidencias:
        doc = frappe.get_doc("Incidencia", inc.name)
        base = {
            "name": inc.name,
            "fecha": doc.fecha,
            "nombre_cliente": doc.nombre_cliente,
        }

        # 🔹 Recorremos cada tabla hija
        data += extract_rows(doc.tabla_cuerpo_dosificador, "Cuerpo Dosificador", base)
        data += extract_rows(doc.tabla_motor_aspersor, "Motor Aspersor", base)
        data += extract_rows(doc.tabla_motor_dosificador, "Motor Dosificador", base)
        data += extract_rows(doc.tabla_gabinete_electronico, "Gabinete Electrónico", base)
        data += extract_rows(doc.tabla_bateria, "Batería", base)
        data += extract_rows(doc.tabla_panel_solar, "Panel Solar", base)
        data += extract_rows(doc.tabla_estructura, "Estructura", base)
        data += extract_rows(doc.tabla_otro, "Otro", base)

    # 🔹 Filtrar por componente si se especifica
    if filters.get("componente"):
        data = [row for row in data if row["componente"] in filters.get("componente")]
    
    # 🔹 Filtrar por año si se especifica 
    if filters.get("anio"): 
        data = [row for row in data if getdate(row["fecha"]).year == int(filters.get("anio"))]

    return data

def extract_rows(tabla, componente, base):
    rows = []
    if not tabla:
        return rows
    for fila in tabla:
        if fila.get("cambio_pieza"):
            rows.append({
                "name": base["name"],
                "fecha": base["fecha"],
                "nombre_cliente": base["nombre_cliente"],
                "componente": componente,
                "pieza_cambiada": fila.pieza_cambiada
            })
    return rows

def get_conditions(filters):
    conditions = {}
    if filters.get("name"):
        conditions["name"] = filters.get("name")

    if filters.get("nombre_cliente"):
        conditions["nombre_cliente"] = ["in", filters.get("nombre_cliente")]

    if filters.get("fecha"):
        fecha_inicio, fecha_fin = filters.get("fecha")
        if fecha_inicio and fecha_fin:
            conditions["fecha"] = ["between", [fecha_inicio, fecha_fin]]

    return conditions

def get_chart_data(data): 
    if not data: 
        return None 

    counts = {} 
    for row in data:
        comp = row["componente"]
        counts[comp] = counts.get(comp, 0) + 1

    labels = list(counts.keys())
    values = list(counts.values()) 

    return { 
        "data": {
            "labels": labels, 
            "datasets": [{
                "name": "Piezas cambiadas",
                "values": values 
            }] 
        }, 
        "type": "pie",  # o "pie"
        "height": 300 
    }
