<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:template match="/book">
        <html>
            <head>
                <title>Книга</title>
                <link rel="stylesheet" type="text/css" href="/css/style.css"/>
            </head>
            <body>
                <h1><xsl:value-of select="title"/></h1>
                <p>ID: <xsl:value-of select="id"/></p>
                <p>Год: <xsl:value-of select="publishYear"/></p>
                <p>ISBN: <xsl:value-of select="isbn"/></p>
                <p>Автор:
                    <a href="{concat('/api/authors/', authorId, '/xml')}">
                        <xsl:value-of select="authorName"/>
                    </a>
                </p>
                <p><a href="/api/books/xml">Все книги</a></p>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>