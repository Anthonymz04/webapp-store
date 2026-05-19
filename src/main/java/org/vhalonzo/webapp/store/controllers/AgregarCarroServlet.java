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
import java.util.Optional;

@WebServlet("/carro/agregar")
public class AgregarCarroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id= Long.parseLong(req.getParameter("id"));
        Connection conn = (Connection) req.getAttribute("conn");
        //ProductoService service = new ProductoServiceImpl();
        System.out.println("agregar carro");

        ProductoService service = new ProductoServiceJdbcImpl(conn);
        Optional<Producto> producto= service.porId(id);
        if(producto.isPresent()){
            ItemCarro item= new ItemCarro(1, producto.get());
            HttpSession session = req.getSession();
            Carro carro= (Carro) session.getAttribute("carro");

            carro.addItemCarro(item);
        }
        resp.sendRedirect(req.getContextPath()+"/carro/ver");

    }
}
