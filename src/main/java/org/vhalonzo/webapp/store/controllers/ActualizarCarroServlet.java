package org.vhalonzo.webapp.store.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.vhalonzo.webapp.store.models.Carro;
import org.vhalonzo.webapp.store.models.ItemCarro;
import org.vhalonzo.webapp.store.models.Producto;
import org.vhalonzo.webapp.store.services.ProductoService;
import org.vhalonzo.webapp.store.services.ProductoServiceJdbcImpl;

import java.io.IOException;
import java.sql.Connection;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.Optional;

@WebServlet("/carro/actualizar")
public class ActualizarCarroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession();
        Carro carro;

        carro = (Carro) session.getAttribute("carro");
        Connection conn = (Connection) req.getAttribute("conn");
        String[] deleteIds = req.getParameterValues("deleteProductos");

        if (deleteIds != null && deleteIds.length > 0) {
            List<String> productoIds = Arrays.asList(deleteIds);
            // Borramos los productos del carrito.
            carro.removeItemsCarro(productoIds);
        }


        Enumeration<String> enumer = req.getParameterNames();

        while (enumer.hasMoreElements()) {
            String paramName = enumer.nextElement();
            if (paramName.startsWith("cant_")) {
                Long id = Long.parseLong(paramName.substring(5));
                int cantidad = Integer.parseInt(req.getParameter(paramName));
                ProductoService service = new ProductoServiceJdbcImpl(conn);
                Optional<Producto> producto = service.porId(id);
                if (producto.isPresent()) {
                    ItemCarro item = new ItemCarro(cantidad, producto.get());

                    carro = (Carro) session.getAttribute("carro");

                    carro.updateItemCarro(item, cantidad);
                }
            }
        }
        resp.sendRedirect(req.getContextPath() + "/carro/ver");
    }
}
