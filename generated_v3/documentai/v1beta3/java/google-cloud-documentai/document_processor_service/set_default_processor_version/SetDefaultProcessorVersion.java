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

package com.google.cloud.documentai.v1beta3;

// [START documentai_v1beta3_documentprocessorservice_set_default_processor_version]
import com.google.cloud.documentai.v1beta3.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1beta3.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1beta3.SetDefaultProcessorVersionRequest;
import com.google.cloud.documentai.v1beta3.SetDefaultProcessorVersionResponse;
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

  public static void setDefaultProcessorVersion(
      String projectId, String locationId, String processorId, String processorVersionId)
      throws Exception {
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentProcessorServiceSettings settings =
        DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint).build();
    try (DocumentProcessorServiceClient client = DocumentProcessorServiceClient.create(settings)) {
      String processor =
          String.format(
              "projects/%s/locations/%s/processors/%s", projectId, locationId, processorId);
      String defaultProcessorVersion =
          String.format(
              "projects/%s/locations/%s/processors/%s/processorVersions/%s",
              projectId, locationId, processorId, processorVersionId);

      SetDefaultProcessorVersionRequest request =
          SetDefaultProcessorVersionRequest.newBuilder()
              .setProcessor(processor)
              .setDefaultProcessorVersion(defaultProcessorVersion)
              .build();

      // Setting the default processor version is a long-running operation.
      SetDefaultProcessorVersionResponse response =
          client.setDefaultProcessorVersionAsync(request).get(5, TimeUnit.MINUTES);

      System.out.println("Default processor version set successfully to: " + defaultProcessorVersion);
    }
  }
}
// [END documentai_v1beta3_documentprocessorservice_set_default_processor_version]