package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.exceptions.BadRequestException;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Service
public class StorageService {

    private static final Logger log = LoggerFactory.getLogger(StorageService.class);

    /** Tamanho máximo permitido por arquivo: 5 MB. */
    private static final long MAX_FILE_SIZE_BYTES = 5L * 1024 * 1024;

    /** formatos aceitos para imagens. */
    private static final List<String> ALLOWED_CONTENT_TYPES = List.of(
            "image/jpeg", "image/jpg", "image/png", "image/gif",
            "image/webp", "image/svg+xml"
    );

    @Autowired
    private Cloudinary cloudinary;

    // ===== Validação =====

    /** alida que o arquivo enviado é uma imagem e está dentro do limite de 5 MB. */
    public void validarArquivoDeImagem(MultipartFile arquivo) {
        if (arquivo == null || arquivo.isEmpty()) {
            throw new BadRequestException("Nenhum arquivo enviado. Envie uma imagem válida.");
        }

        String contentType = arquivo.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new BadRequestException(
                    "Tipo de arquivo inválido: '" + contentType + "'. " +
                    "Apenas imagens são aceitas (JPEG, PNG, GIF, WebP).");
        }

        if (arquivo.getSize() > MAX_FILE_SIZE_BYTES) {
            long tamanhoMB = arquivo.getSize() / (1024 * 1024);
            throw new BadRequestException(
                    "Arquivo muito grande (" + tamanhoMB + " MB). " +
                    "O tamanho máximo permitido é 5 MB.");
        }

        log.debug("Arquivo '{}' validado: tipo={}, tamanho={} bytes",
                arquivo.getOriginalFilename(), contentType, arquivo.getSize());
    }

    // ===== Upload =====

    /** Faz upload de uma imagem para o Cloudinary. */
    @SuppressWarnings("unchecked")
    public String upload(String pasta, MultipartFile arquivo, String idPublico) {
        log.info("Iniciando upload para Cloudinary: pasta={}, public_id={}, arquivo={}",
                pasta, idPublico, arquivo.getOriginalFilename());
        try {
            Map<String, Object> resultado = cloudinary.uploader().upload(
                    arquivo.getBytes(),
                    ObjectUtils.asMap(
                            "folder", pasta,
                            "public_id", idPublico,
                            "overwrite", true,
                            "resource_type", "image"
                    ));
            String secureUrl = resultado.get("secure_url").toString();
            log.info("Upload concluído com sucesso: public_id={}/{}, url={}",
                    pasta, idPublico, secureUrl);
            return secureUrl;

        } catch (Exception e) {
            log.error("Falha no upload para Cloudinary: pasta={}, public_id={}, erro={}",
                    pasta, idPublico, e.getMessage(), e);
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Falha no upload da imagem: " + e.getMessage());
        }
    }

    // ===== Remoção =====

    /** Remove uma imagem do Cloudinary usando a URL retornada no upload.  */
    public void delete(String pasta, String url) {
        String idPublico = pasta + "/" + url.replaceAll(".*/", "").replaceAll("\\.[^.]+$", "");
        log.info("Removendo imagem do Cloudinary: public_id={}", idPublico);
        try {
            cloudinary.uploader().destroy(
                    idPublico,
                    ObjectUtils.asMap("resource_type", "image"));
            log.info("Imagem removida com sucesso: public_id={}", idPublico);
        } catch (Exception e) {
            log.error("Erro ao remover imagem do Cloudinary: public_id={}, erro={}",
                    idPublico, e.getMessage(), e);
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Erro ao remover a imagem do Cloudinary: " + e.getMessage());
        }
    }
}
