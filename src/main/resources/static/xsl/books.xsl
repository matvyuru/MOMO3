<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:template match="/books">
        <html>
            <head>
                <title>Книги</title>
                <link rel="stylesheet" type="text/css" href="/css/style.css"/>
            </head>
            <body>
                <h1>Книги</h1>
                <table border="1">
                    <tr><th>ID</th><th>Название</th><th>Год</th><th>ISBN</th><th>Автор</th></tr>
                    <xsl:for-each select="book">
                        <tr>
                            <td><xsl:value-of select="id"/></td>
                            <td><xsl:value-of select="title"/></td>
                            <td><xsl:value-of select="publishYear"/></td>
                            <td><xsl:value-of select="isbn"/></td>
                            <td>
                                <a href="{concat('/api/authors/', authorId, '/xml')}">
                                    <xsl:value-of select="authorName"/>
                                </a>
                            </td>
                        </tr>
                    </xsl:for-each>
                </table>
                <p><a href="/api/authors/xml">Все авторы</a></p>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>