package model.dao;

import model.dto.PizzaResumenDTO;
import model.entity.Pizza;
import model.util.EntityManagerUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PizzaDAOImpl implements PizzaDAO {

    @Override
    public boolean insertar(Pizza pizza) {
        String sql = "INSERT INTO pizzas (nombre, descripcion, precio, disponible) VALUES (?, ?, ?, ?)";
        try (Connection conn = EntityManagerUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pizza.getNombre());
            ps.setString(2, pizza.getDescripcion());
            ps.setBigDecimal(3, pizza.getPrecio());
            ps.setBoolean(4, pizza.isDisponible());

            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            throw new PizzaDAOException("Error al insertar la pizza en la base de datos.", e);
        }
    }

    @Override
    public Pizza obtenerPorId(int id) {
        String sql = "SELECT * FROM pizzas WHERE id = ?";
        Pizza pizza = null;

        try (Connection conn = EntityManagerUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    pizza = new Pizza();
                    pizza.setId(rs.getInt("id"));
                    pizza.setNombre(rs.getString("nombre"));
                    pizza.setDescripcion(rs.getString("descripcion"));
                    pizza.setPrecio(rs.getBigDecimal("precio"));
                    pizza.setDisponible(rs.getBoolean("disponible"));
                }
            }
        } catch (SQLException e) {
            throw new PizzaDAOException("Error al obtener la pizza de la base de datos.", e);
        }
        return pizza;
    }

    @Override
    public List<Pizza> obtenerPorNombre(String nombre) {
        List<Pizza> lista = new ArrayList<>();
        String sql = "SELECT * FROM pizzas WHERE nombre LIKE ?";

        try (Connection conn = EntityManagerUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + nombre + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pizza pizza = new Pizza();
                    pizza.setId(rs.getInt("id"));
                    pizza.setNombre(rs.getString("nombre"));
                    pizza.setDescripcion(rs.getString("descripcion"));
                    pizza.setPrecio(rs.getBigDecimal("precio"));
                    pizza.setDisponible(rs.getBoolean("disponible"));
                    lista.add(pizza);
                }
            }
        } catch (SQLException e) {
            throw new PizzaDAOException("Error al obtener las pizzas de la base de datos.", e);
        }
        return lista;
    }

    @Override
    public List<Pizza> obtenerTodas() {
        List<Pizza> lista = new ArrayList<>();
        String sql = "SELECT * FROM pizzas";

        try (Connection conn = EntityManagerUtil.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Pizza pizza = new Pizza();
                pizza.setId(rs.getInt("id"));
                pizza.setNombre(rs.getString("nombre"));
                pizza.setDescripcion(rs.getString("descripcion"));
                pizza.setPrecio(rs.getBigDecimal("precio"));
                pizza.setDisponible(rs.getBoolean("disponible"));
                lista.add(pizza);
            }
        } catch (SQLException e) {
            throw new PizzaDAOException("Error al obtener las pizzas de la base de datos.", e);
        }
        return lista;
    }

    @Override
    public List<PizzaResumenDTO> obtenerResumen() {
        List<PizzaResumenDTO> lista = new ArrayList<>();
        String sql = "SELECT nombre, precio FROM pizzas";

        try (Connection conn = EntityManagerUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new PizzaResumenDTO(
                        rs.getString("nombre"),
                        rs.getBigDecimal("precio")
                ));
            }
        } catch (SQLException e) {
            throw new PizzaDAOException("Error al obtener las pizzas de la base de datos.", e);
        }
        return lista;
    }

    @Override
    public boolean actualizar(Pizza pizza) {
        String sql = "UPDATE pizzas SET nombre=?, descripcion=?, precio=?, disponible=? WHERE id=?";
        try (Connection conn = EntityManagerUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pizza.getNombre());
            ps.setString(2, pizza.getDescripcion());
            ps.setBigDecimal(3, pizza.getPrecio());
            ps.setBoolean(4, pizza.isDisponible());
            ps.setInt(5, pizza.getId());

            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            throw new PizzaDAOException("Error al actualizar la pizza en la base de datos.", e);
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM pizzas WHERE id = ?";
        try (Connection conn = EntityManagerUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);

            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            throw new PizzaDAOException("Error al eliminar la pizza en la base de datos.", e);
        }
    }
}