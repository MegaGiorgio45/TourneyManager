/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

import java.awt.Component;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author fabri
 */
public class ImagenUtil {

    // abre un JFileChooser y devuelve la ruta de la imagen o null si se cancela
    public static String elegirImagen(Component padre) {
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Elegir logo");
        selector.setFileFilter(new FileNameExtensionFilter("Imagenes (png, jpg, jpeg, gif)", "png", "jpg", "jpeg", "gif"));

        int opcion = selector.showOpenDialog(padre);
        if (opcion == JFileChooser.APPROVE_OPTION) {
            return selector.getSelectedFile().getAbsolutePath();
        }
        return null;
    }

    public static ImageIcon escalar(String ruta, int ancho, int alto) {
        ImageIcon icono = new ImageIcon(ruta);
        Image imagen = icono.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
        return new ImageIcon(imagen);
    }
}
