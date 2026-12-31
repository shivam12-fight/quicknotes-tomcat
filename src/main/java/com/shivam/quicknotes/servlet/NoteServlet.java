package com.shivam.quicknotes.servlet;

import com.shivam.quicknotes.store.NoteStore;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public final class NoteServlet extends HttpServlet {
    private static final String STORE_ATTRIBUTE = NoteStore.class.getName();

    private NoteStore noteStore;

    @Override
    public void init() {
        Object existingStore = getServletContext().getAttribute(STORE_ATTRIBUTE);
        if (existingStore instanceof NoteStore) {
            noteStore = (NoteStore) existingStore;
        } else {
            noteStore = new NoteStore();
            getServletContext().setAttribute(STORE_ATTRIBUTE, noteStore);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        showNotes(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            String text = request.getParameter("text");
            if (text == null || text.trim().isEmpty()
                    || text.trim().length() > NoteStore.MAX_NOTE_LENGTH) {
                request.setAttribute("error",
                        "Note ko 1 se " + NoteStore.MAX_NOTE_LENGTH + " characters ka rakhein.");
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                showNotes(request, response);
                return;
            }
            noteStore.addNote(text);
        } else if ("delete".equals(action)) {
            String id = request.getParameter("id");
            if (!noteStore.deleteNote(id)) {
                request.setAttribute("error", "Yeh note nahi mila. List refresh karke dobara try karein.");
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                showNotes(request, response);
                return;
            }
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown note action.");
            return;
        }

        response.sendRedirect(request.getContextPath() + "/notes");
    }

    private void showNotes(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("notes", noteStore.getNotes());
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}