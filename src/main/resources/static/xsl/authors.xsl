<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:template match="/authors">
        <html>
            <head>
                <title>Авторы</title>
                <link rel="stylesheet" type="text/css" href="/css/style.css"/>
            </head>
            <body>
                <h1>Авторы</h1>
                <table border="1">
                    <tr><th>ID</th><th>Имя</th><th>Фамилия</th><th>Страна</th><th>Книги</th></tr>
                    <xsl:for-each select="author">
                        <tr>
                            <td><xsl:value-of select="id"/></td>
                            <td><xsl:value-of select="firstName"/></td>
                            <td><xsl:value-of select="lastName"/></td>
                            <td><xsl:value-of select="country"/></td>
                            <td>
                                <a href="{concat('/api/books/author/', id, '/xml')}">Книги</a>
                            </td>
                        </tr>
                    </xsl:for-each>
                </table>
                <p><a href="/api/books/xml">Все книги</a></p>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>