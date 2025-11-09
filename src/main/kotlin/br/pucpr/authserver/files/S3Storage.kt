package br.pucpr.authserver.files

import br.pucpr.authserver.users.User
import com.amazonaws.auth.EnvironmentVariableCredentialsProvider
import com.amazonaws.services.s3.AmazonS3
import com.amazonaws.services.s3.AmazonS3ClientBuilder
import com.amazonaws.regions.Regions
import com.amazonaws.services.s3.model.ObjectMetadata
import com.amazonaws.services.s3.transfer.TransferManagerBuilder
import org.springframework.core.io.InputStreamResource
import org.springframework.core.io.Resource
import org.springframework.stereotype.Component
import org.springframework.web.multipart.MultipartFile

@Component
class S3Storage: FileStorage {
    val s3: AmazonS3 = AmazonS3ClientBuilder.standard()
        .withRegion(Regions.US_EAST_1)
        .withCredentials(EnvironmentVariableCredentialsProvider())
        .build()

    override fun save(user: User, path: String, file: MultipartFile): String {
            val contentType = file.contentType!!

            val transformManager = TransferManagerBuilder.standard()
                .withS3Client(s3)
                .build()

        val meta = ObjectMetadata()
        meta.contentType = contentType
        meta.contentLength = file.size
        meta.userMetadata["userId"] = "${user.id}"
        meta.userMetadata["originalFilename"] = file.originalFilename

        transformManager
            .upload(BUCKET, path, file.inputStream, meta)
            .waitForUploadResult()

        return path
    }

    override fun load(path: String): Resource? = InputStreamResource(
        s3.getObject(BUCKET, path.replace("!", "/"))
            .objectContent
    )

    //fun urlFor(path: String) = "https://$BUCKET.s3.amazonaws.com/$path"
    override fun urlFor(path: String) = "https://d1h30n8vm1x4xl.cloudfront.net/$path"
    companion object {
        private const val BUCKET = "karleia-authserver-public"
    }
 }