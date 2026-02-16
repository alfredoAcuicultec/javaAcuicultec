# reporte.py
import frappe
from frappe import _, msgprint
from frappe.utils import getdate, nowdate, add_days

app_include_css = [
    "styles.css"
]

def execute(filters=None):
    if not filters: 
        filters = {}
    columns, data = [], []

    columns = get_columns()
    cs_data = get_cs_data(filters)

    if not cs_data:
        msgprint(_('No hay datos con esos filtros'))
        return columns, cs_data
    
    data = []
    for d in cs_data:
        row = frappe._dict({
            'name': d["name"],
            'nombre_cliente': d["nombre_cliente"],
            'estado_registro': d["estado_registro"],
            'fecha': d["fecha"],
            'se_resolvio': d["se_resolvio"],
            # 🔹 incluir los checks
	    'check_dosificador': d["check_dosificador"],
            'check_gabinete': d["check_gabinete"], 
            'check_bateria': d["check_bateria"], 
            'check_panelsolar': d["check_panelsolar"], 
            'check_estructura': d["check_estructura"], 
            'check_otro': d["check_otro"]
        })
        data.append(row)

    chart = get_chart_data(data, filters)
    report_summary = get_report_summary(data, filters)

    return columns, data, None, chart, report_summary

def get_columns():
    return [
        {
            'fieldname': 'name',
            'label': _('Incidencia'),
            'fieldtype': 'Link',
            'options': 'Incidencia',
            'width': 90
        },
        {
            'fieldname': 'fecha',
            'label': _('Fecha'),
            'fieldtype': 'Date',
            'width': 100
        },
        {
            'fieldname': 'nombre_cliente',
            'label': _('Cliente'),
            'fieldtype': 'Data',
            'width': 200
        },
        {
            'fieldname': 'estado_registro',
            'label': _('Estado'),
            'fieldtype': 'Data',
            'width': 140
        }
    ]

def get_cs_data(filters):
    conditions = get_conditions(filters)

    incidencias = frappe.get_all(
        'Incidencia',
        fields=['name'],
        filters=conditions,
        order_by='name asc'
    )

    data = []
    for inc in incidencias:
        doc = frappe.get_doc("Incidencia", inc.name)

        row = {
            "name": doc.name,
            "nombre_cliente": doc.nombre_cliente,
            "estado_registro": doc.estado_registro,
            "fecha": doc.fecha,
            "se_resolvio": doc.se_resolvio,
	    # Campos booleanos para el gráfico
	    "check_dosificador": doc.check_dosificador, 
            "check_gabinete": doc.check_gabinete,
            "check_bateria": doc.check_bateria,
            "check_panelsolar": doc.check_panelsolar,
            "check_estructura": doc.check_estructura,
            "check_otro": doc.check_otro
        }
        data.append(row)

    # 🔹 Filtrar por año aquí
    if filters.get("anio"):
        data = [row for row in data if row["fecha"].year == int(filters.get("anio"))]
    
    return data

def get_conditions(filters):
    conditions = {}
    if filters.get("nombre_cliente"):
        conditions["codigo_cliente"] = ["in", filters.get("nombre_cliente")]

    if filters.get("fecha"):
        fecha_inicio, fecha_fin = filters.get("fecha")
        if fecha_inicio and fecha_fin:
            conditions["fecha"] = ["between", [fecha_inicio, fecha_fin]]

    if filters.get("estado_registro"):
        conditions["estado_registro"] = ["in", filters.get("estado_registro")]

    # 🔹 Aquí añadimos los checks
    if filters.get("check_dosificador") == 1:
        conditions["check_dosificador"] = 1
    if filters.get("check_gabinete") == 1:
        conditions["check_gabinete"] = 1
    if filters.get("check_bateria") == 1:
        conditions["check_bateria"] = 1
    if filters.get("check_panelsolar") == 1:
        conditions["check_panelsolar"] = 1
    if filters.get("check_estructura") == 1:
        conditions["check_estructura"] = 1
    if filters.get("check_otro") == 1:
        conditions["check_otro"] = 1

    return conditions

def get_chart_data(data, filters=None):
    if not data:
        return None

    # 🔹 Contador por checks
    checks = {
        "Dosificador": 0,
        "Gabinete Electrónico": 0,
        "Batería": 0,
        "Panel Solar": 0,
        "Estructura": 0,
        "Otro": 0
    }

    for entry in data:
        if entry.get("check_dosificador"):
            checks["Dosificador"] += 1
        if entry.get("check_gabinete"):
            checks["Gabinete Electrónico"] += 1
        if entry.get("check_bateria"):
            checks["Batería"] += 1
        if entry.get("check_panelsolar"):
            checks["Panel Solar"] += 1
        if entry.get("check_estructura"):
            checks["Estructura"] += 1
        if entry.get("check_otro"):
            checks["Otro"] += 1
    

    labels = list(checks.keys())
    values = list(checks.values())

    return {
        'data': {
            'labels': labels,
            'datasets': [{
                'name': 'Falla',
                'values': values
            }]
        },
        'type': 'pie',
        'height': 300
    }


def get_report_summary(data, filters=None):
    if not data:
        return None

    total_incidencias = len(data)
    clientes = set()
    hoy = frappe.utils.today()
    incidencias_hoy = 0
    no_resueltas = 0
    en_espera = 0
    resuelto = 0
    reagendar = 0
    asistencia_remota = 0
    #INCIDENCIAS TOTALES RESUELTAS
    resuelto_total = 0

    if filters and filters.get("fecha"):
        fecha_inicio, fecha_fin = filters.get("fecha")
        inicio_rango = getdate(fecha_inicio)
        fin_rango = getdate(fecha_fin)
    else:
        hoy = getdate(nowdate())
        inicio_rango = add_days(hoy, -hoy.weekday())
        fin_rango = add_days(inicio_rango, 5)

    # 🔹 Contador por checks
    checks = {
        "Dosificador": 0,
        "Gabinete Electrónico": 0,
        "Batería": 0,
        "Panel Solar": 0,
        "Estructura": 0,
        "Otro": 0
    }

    for d in data:
        if d.nombre_cliente:
            clientes.add(d.nombre_cliente)

        if getdate(d.fecha) == getdate(hoy):
            incidencias_hoy += 1

        if d.se_resolvio == "No":
            no_resueltas += 1

        # 🔹 Contar checks
        if d.get("check_dosificador"):
            checks["Dosificador"] += 1
        if d.get("check_gabinete"):
            checks["Gabinete Electrónico"] += 1
        if d.get("check_bateria"):
            checks["Batería"] += 1
        if d.get("check_panelsolar"):
            checks["Panel Solar"] += 1
        if d.get("check_estructura"):
            checks["Estructura"] += 1
        if d.get("check_otro"):
            checks["Otro"] += 1
        # INCIDENCIAS RESUELTAS TOTALES    
        if d.estado_registro == "Resuelto":
            resuelto_total += 1
        fecha = getdate(d.fecha) if d.fecha else None
        if fecha and inicio_rango <= fecha <= fin_rango:
            if d.estado_registro == "En espera de visita":
                en_espera += 1
            elif d.estado_registro == "Resuelto":
                resuelto += 1
            elif d.estado_registro == "Reagendar":
                reagendar += 1
            elif d.estado_registro == "Asistencia Remota":
                asistencia_remota += 1

            

    # 🔹 Falla más común según los checks
    falla_mas_comun = "-"
    if any(checks.values()):
        falla_mas_comun = max(checks, key=checks.get)

    return [
        {"value": len(data), "indicator": "Blue", "label": "Total Incidencias", "datatype": "Int"},
        {"value": len(clientes), "indicator": "Green", "label": "Clientes Afectados", "datatype": "Int"},
        {"value": falla_mas_comun, "indicator": "Orange", "label": "Falla más común", "datatype": "Data"},
        {"value": incidencias_hoy, "indicator": "Red" if incidencias_hoy > 5 else "Green", "label": "Incidencias Hoy", "datatype": "Int"},
        {"value": no_resueltas, "indicator": "Red", "label": "Incidencias No Resueltas", "datatype": "Int"},
        {"value": "", "indicator": "Red", "label": "De la semana:", "datatype": "Data"},
        {"value": en_espera, "indicator": "Red", "label": "En espera de visita", "datatype": "Int"},
        {"value": resuelto, "indicator": "Green", "label": "Resuelto", "datatype": "Int"},
        {"value": reagendar, "indicator": "Orange", "label": "Reagendar", "datatype": "Int"},
        {"value": asistencia_remota, "indicator": "Green", "label": "Asistencia Remota", "datatype": "Int"},
	    {"value": resuelto_total, "indicator": "Green", "label": "Incidencias Resueltas", "datatype": "Int"}
    ]