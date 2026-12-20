package service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Pasul 1 din RAG: "ingestia".
 * PDF -> pagini -> fragmente mici -> embeddings (vectori) -> salvate in pgvector.
 */
@Service
public class UploadService {

    private static final Logger log = LoggerFactory.getLogger(UploadService.class);

    private final VectorStore vectorStore;
    private final TokenTextSplitter splitter = new TokenTextSplitter();

    public UploadService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public int ingest(MultipartFile file) throws IOException {
        String fileName = file.getOriginalFilename() != null ? file.getOriginalFilename() : "document.pdf";

        // Un Document per pagina -> pastram numarul paginii pentru citare.
        List<Document> pages = readPages(file.getBytes(), fileName);

        // Pagini lungi -> fragmente (~800 tokeni). Metadata se copiaza pe fiecare fragment.
        List<Document> chunks = splitter.apply(pages);
        chunks.forEach(c -> c.getMetadata().put("source", fileName));

        // Aici se calculeaza embeddings (prin Ollama) si se scriu in Postgres.
        vectorStore.add(chunks);

        log.info("Indexat {}: {} pagini, {} fragmente", fileName, pages.size(), chunks.size());
        return chunks.size();
    }

    /**
     * Extragere simpla cu PDFTextStripper, pagina cu pagina.
     * (PagePdfDocumentReader pierdea text in documentele cu tabele/casete.)
     */
    private List<Document> readPages(byte[] pdf, String fileName) throws IOException {
        List<Document> pages = new ArrayList<>();
        try (PDDocument doc = Loader.loadPDF(pdf)) {
            PDFTextStripper stripper = new PDFTextStripper();
            stripper.setSortByPosition(true);          // ordine de citire mai buna in tabele
            for (int p = 1; p <= doc.getNumberOfPages(); p++) {
                stripper.setStartPage(p);
                stripper.setEndPage(p);
                String text = stripper.getText(doc).trim();
                if (!text.isBlank()) {
                    var metadata = new HashMap<String, Object>();
                    metadata.put("page_number", p);
                    metadata.put("file_name", fileName);
                    pages.add(new Document(text, metadata));
                }
            }
        }
        return pages;
    }
}