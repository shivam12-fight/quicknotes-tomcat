<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>QuickNotes</title>
  <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
  <main class="container">
    <header class="page-header">
      <p class="eyebrow">YOUR PERSONAL SPACE</p>
      <h1>QuickNotes</h1>
      <p class="subtitle">Capture a thought before it slips away.</p>
    </header>

    <section class="panel" aria-labelledby="add-heading">
      <h2 id="add-heading">Add a note</h2>
      <form action="<c:url value='/notes'/>" method="post">
        <input type="hidden" name="action" value="add">
        <label for="note-text">What's on your mind?</label>
        <textarea id="note-text" name="text" rows="4" maxlength="500"
                  placeholder="Write your note here..." required></textarea>
        <div class="form-footer">
          <span class="hint">Up to 500 characters</span>
          <button type="submit">Save note</button>
        </div>
      </form>
    </section>

    <c:if test="${not empty error}">
      <p class="alert" role="alert"><c:out value="${error}"/></p>
    </c:if>

    <section class="notes-section" aria-labelledby="notes-heading">
      <div class="section-heading">
        <h2 id="notes-heading">Your notes</h2>
        <span class="count"><c:out value="${notes.size()}"/> saved</span>
      </div>

      <c:choose>
        <c:when test="${empty notes}">
          <div class="empty-state">
            <p class="empty-icon" aria-hidden="true">✎</p>
            <h3>No notes yet</h3>
            <p>Your saved notes will show up here.</p>
          </div>
        </c:when>
        <c:otherwise>
          <div class="note-list">
            <c:forEach var="note" items="${notes}">
              <article class="note-card">
                <p class="note-text"><c:out value="${note.text}"/></p>
                <form action="<c:url value='/notes'/>" method="post">
                  <input type="hidden" name="action" value="delete">
                  <input type="hidden" name="id" value="<c:out value='${note.id}'/>">
                  <button class="delete-button" type="submit"
                          aria-label="Delete note">Delete</button>
                </form>
              </article>
            </c:forEach>
          </div>
        </c:otherwise>
      </c:choose>
    </section>

    <footer>Notes are stored in memory and reset when the server restarts.</footer>
  </main>
</body>
</html>