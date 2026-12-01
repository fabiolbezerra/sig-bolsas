package br.edu.ufra.bean.converter;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter(value = "situacaoConverter")
public class SituacaoConverter implements Converter {

    @Override
    public Object getAsObject(FacesContext fc, UIComponent uic, String string) {
        if (string == null || string.trim().isEmpty()) {
            return null;
        }
        switch (string) {
            case "Pendente":   return 'P';
            case "Homologada": return 'H';
            case "Aprovada":   return 'A';
            case "Indeferida": return 'I';
            default:           return null;
        }
    }

    @Override
    public String getAsString(FacesContext fc, UIComponent uic, Object object) {
        if (object == null || !(object instanceof Character)) {
            return "";
        }
        switch ((Character) object) {
            case 'P': return "Pendente";
            case 'H': return "Homologada";
            case 'A': return "Aprovada";
            case 'I': return "Indeferida";
            default:  return "-";
        }
    }
}
