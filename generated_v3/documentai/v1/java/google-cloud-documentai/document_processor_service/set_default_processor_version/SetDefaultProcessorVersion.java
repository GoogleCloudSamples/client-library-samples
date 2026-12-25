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

package com.google.cloud.documentai.v1;

// [START documentai_v1_documentprocessorservice_set_default_processor_version]
import com.google.cloud.documentai.v1.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1.SetDefaultProcessorVersionRequest;
import com.google.cloud.documentai.v1.SetDefaultProcessorVersionResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class SetDefaultProcessorVersion {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String processorId = "example-processor_id";
    String processorVersionId = "example-processor_version_id";
    setDefaultProcessorVersion(projectId, locationId, processorId, processorVersionId);
  }

  /** Sets the default processor version for a Document AI processor. */
  public static void setDefaultProcessorVersion(
      String projectId, String locationId, String processorId, String processorVersionId)
      throws Exception {
    DocumentProcessorServiceSettings settings =
        DocumentProcessorServiceSettings.newBuilder()
            .setEndpoint(String.format("%s-documentai.googleapis.com:443", locationId))
            .build();
    try (DocumentProcessorServiceClient client = DocumentProcessorServiceClient.create(settings)) {
      String defaultProcessorVersion =
          String.format(
              "projects/%s/locations/%s/processors/%s/processorVersions/%s",
              projectId, locationId, processorId, processorVersionId);
      String processor =
          String.format(
              "projects/%s/locations/%s/processors/%s", projectId, locationId, processorId);

      SetDefaultProcessorVersionRequest request =
          SetDefaultProcessorVersionRequest.newBuilder()
              .setProcessor(processor)
              .setDefaultProcessorVersion(defaultProcessorVersion)
              .build();

      // SetDefaultProcessorVersion is a long-running operation; wait for completion.
      SetDefaultProcessorVersionResponse response =
          client.setDefaultProcessorVersionAsync(request).get(5, TimeUnit.MINUTES);

      System.out.println("Set default processor version successfully: " + defaultProcessorVersion);
    }
  }
}
// [END documentai_v1_documentprocessorservice_set_default_processor_version]