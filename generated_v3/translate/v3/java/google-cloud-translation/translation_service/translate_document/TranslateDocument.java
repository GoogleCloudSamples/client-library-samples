// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.translate.v3;

// [START translate_v3_translationservice_translate_document]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.translate.v3.DocumentInputConfig;
import com.google.cloud.translate.v3.TranslateDocumentRequest;
import com.google.cloud.translate.v3.TranslateDocumentResponse;
import com.google.cloud.translate.v3.TranslationServiceClient;
import com.google.protobuf.ByteString;
import java.io.IOException;

public class TranslateDocument {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    translateDocument(projectId, locationId);
  }

  public static void translateDocument(String projectId, String locationId) throws Exception {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String targetLanguageCode = "fr";

      // Populate document_input_config using inline document bytes with extractable text
      DocumentInputConfig documentInputConfig =
          DocumentInputConfig.newBuilder()
              .setContent(
                  ByteString.copyFromUtf8(
                      "%PDF-1.4\n"
                          + "1 0 obj\n"
                          + "<</Type /Catalog /Pages 2 0 R>>\n"
                          + "endobj\n"
                          + "2 0 obj\n"
                          + "<</Type /Pages /Kids [3 0 R] /Count 1>>\n"
                          + "endobj\n"
                          + "3 0 obj\n"
                          + "<</Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] /Resources"
                          + " <</Font <</F1 4 0 R>>>> /Contents 5 0 R>>\n"
                          + "endobj\n"
                          + "4 0 obj\n"
                          + "<</Type /Font /Subtype /Type1 /BaseFont /Helvetica>>\n"
                          + "endobj\n"
                          + "5 0 obj\n"
                          + "<</Length 44>>\n"
                          + "stream\n"
                          + "BT /F1 24 Tf 100 700 Td (Hello world) Tj ET\n"
                          + "endstream\n"
                          + "endobj\n"
                          + "xref\n"
                          + "0 6\n"
                          + "0000000000 65535 f \n"
                          + "0000000009 00000 n \n"
                          + "0000000056 00000 n \n"
                          + "0000000110 00000 n \n"
                          + "0000000229 00000 n \n"
                          + "0000000296 00000 n \n"
                          + "trailer\n"
                          + "<</Size 6 /Root 1 0 R>>\n"
                          + "startxref\n"
                          + "387\n"
                          + "%%EOF\n"))
              .setMimeType("application/pdf")
              .build();

      TranslateDocumentRequest request =
          TranslateDocumentRequest.newBuilder()
              .setParent(parent)
              .setTargetLanguageCode(targetLanguageCode)
              .setDocumentInputConfig(documentInputConfig)
              .build();

      TranslateDocumentResponse response = client.translateDocument(request);

      System.out.println("Document translated successfully.");
      System.out.println(
          "Detected language code: " + response.getDocumentTranslation().getDetectedLanguageCode());
      System.out.println("MIME type: " + response.getDocumentTranslation().getMimeType());
      System.out.println(
          "Translated byte streams count: "
              + response.getDocumentTranslation().getByteStreamOutputsCount());
    } catch (ApiException e) {
      System.err.println(
          "Error: TranslateDocument request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize TranslationServiceClient: " + e.getMessage());
    }
  }
}
// [END translate_v3_translationservice_translate_document]