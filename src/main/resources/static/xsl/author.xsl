<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:template match="/author">
        <html>
            <head>
                <title>Автор</title>
                <link rel="stylesheet" type="text/css" href="/css/style.css"/>
            </head>
            <body>
                <h1><xsl:value-of select="firstName"/> <xsl:value-of select="lastName"/></h1>
                <p>ID: <xsl:value-of select="id"/></p>
                <p>Страна: <xsl:value-of select="country"/></p>
                <p><a href="/api/authors/xml">Все авторы</a></p>
                <p><a href="{concat('/api/books/author/', id, '/xml')}">Книги автора</a></p>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>